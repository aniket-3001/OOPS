package shop;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;
import org.mockito.InOrder;

class OrderServiceTest {
    private InventoryRepository inventory;
    private PaymentGateway payments;
    private OrderService service;

    @BeforeEach                                   // JUnit 4: @Before
    void setUp() {
        inventory = mock(InventoryRepository.class);          // a test double created by Mockito
        payments = mock(PaymentGateway.class);
        service = new OrderService(inventory, payments);
    }

    @Test
    void placesOrderChargesPaymentAndReducesStock() {
        when(inventory.stockOf("book")).thenReturn(10);                       // stubbing
        when(payments.charge("ann", 2500)).thenReturn("ref-1");

        String ref = service.placeOrder("ann", "book", 5, 500);

        assertEquals("ref-1", ref);
        verify(payments).charge("ann", 2500);                                 // interaction verification
        verify(inventory).reduce("book", 5);
    }

    @Test
    void rejectsWhenStockIsInsufficient_andDoesNotCharge() {
        when(inventory.stockOf("book")).thenReturn(2);
        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> service.placeOrder("ann", "book", 5, 500));
        assertTrue(ex.getMessage().contains("insufficient stock"));
        verifyNoInteractions(payments);                                       // nothing was charged
        verify(inventory, never()).reduce(anyString(), anyInt());
    }

    @Test
    void declinedPaymentLeavesStockUntouched() {
        when(inventory.stockOf("book")).thenReturn(10);
        when(payments.charge(anyString(), anyLong())).thenThrow(new PaymentException("declined"));
        assertThrows(PaymentException.class, () -> service.placeOrder("ann", "book", 1, 500));
        verify(inventory, never()).reduce(any(), anyInt());
    }

    @Test
    void chargesTheRightAmount_withArgumentCaptor() {
        when(inventory.stockOf("pen")).thenReturn(100);
        when(payments.charge(anyString(), anyLong())).thenReturn("r");
        service.placeOrder("bob", "pen", 3, 120);
        ArgumentCaptor<Long> amount = ArgumentCaptor.forClass(Long.class);
        verify(payments).charge(eq("bob"), amount.capture());
        assertEquals(360L, amount.getValue());
    }

    @Test
    void paymentIsTakenBeforeStockIsReduced() {
        when(inventory.stockOf("pen")).thenReturn(5);
        when(payments.charge(any(), anyLong())).thenReturn("r");
        service.placeOrder("c", "pen", 1, 10);
        InOrder order = inOrder(payments, inventory);
        order.verify(payments).charge(any(), anyLong());
        order.verify(inventory).reduce("pen", 1);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -100})
    void rejectsNonPositiveQuantities(int quantity) {
        assertThrows(IllegalArgumentException.class, () -> service.placeOrder("ann", "book", quantity, 500));
    }

    @ParameterizedTest(name = "{0} x {1} cents = {2}")
    @CsvSource({"1, 500, 500", "3, 120, 360", "10, 5, 50"})
    void totalIsQuantityTimesPrice(int quantity, long price, long expectedTotal) {
        when(inventory.stockOf(anyString())).thenReturn(1000);
        when(payments.charge(anyString(), anyLong())).thenReturn("r");
        service.placeOrder("ann", "x", quantity, price);
        verify(payments).charge("ann", expectedTotal);
    }

    @Nested
    @DisplayName("when the stock is exactly the quantity")
    class ExactStock {
        @Test void orderSucceeds() {
            when(inventory.stockOf("book")).thenReturn(5);
            when(payments.charge(any(), anyLong())).thenReturn("ok");
            assertAll(() -> assertEquals("ok", service.placeOrder("ann", "book", 5, 1)),
                      () -> verify(inventory).reduce("book", 5));
        }
    }
}

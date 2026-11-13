package demo;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;

/** JSON is the usual way to exchange objects between services: text, language independent, human readable. */
public class JsonDemo {
    // Jackson 2.12+ supports records
    public record Order(String id, int quantity, List<String> items) { }

    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        Order order = new Order("o-1", 2, List.of("book", "pen"));

        String json = mapper.writeValueAsString(order);      // object -> JSON text
        System.out.println(json);

        Order back = mapper.readValue(json, Order.class);     // JSON text -> object
        System.out.println(back + " equal? " + back.equals(order));

        // unknown fields: a newer producer added "coupon"; by default Jackson rejects it
        String newer = "{\"id\":\"o-2\",\"quantity\":1,\"items\":[],\"coupon\":\"X\"}";
        try { mapper.readValue(newer, Order.class); }
        catch (com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException e) { System.out.println("rejected unknown field: " + e.getPropertyName()); }
        mapper.configure(com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        System.out.println(mapper.readValue(newer, Order.class));
    }
}

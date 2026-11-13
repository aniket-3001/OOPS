package shop;

public interface InventoryRepository {
    int stockOf(String sku);
    void reduce(String sku, int quantity);
}

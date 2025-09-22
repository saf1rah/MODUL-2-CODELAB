public class main {
    public static void main(String[] args) {
        // Membuat objek Product
        Product prod = new Product("Smartphone", 699.99, 50);
        // Membuat objek Inventory
        Inventory inv = new Inventory(prod, "Warehouse A");

        // Menampilkan informasi inventaris
        inv.showInventory();
        // Menambahkan 10 ke stok produk
        prod.applyStockAdjustment(10);
        // Menampilkan informasi inventaris setelah penyesuaian stok
        inv.showInventory();
    }
}

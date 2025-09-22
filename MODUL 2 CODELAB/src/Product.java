public class Product {
    private String name;
    private double price;
    private int stock;

    // Konstanta untuk diskon 10%
    private static final double DISCOUNT_RATE = 0.9; //menyimpan nilai diskon

    // Constructor
    public Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // Getter dan Setter
    public static String getName(Product product) {
        return product.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    // Metode untuk menghitung diskon
    private double calculateDiscount() { return getPrice() * DISCOUNT_RATE;
    } //perhitungan dipindah ke calculate, refactor

    public void displayProduct() { //discountedpricce, langsung hitung diskon ini
        System.out.println("Product Name: " + getName(this));
        System.out.println("Price: $" + getPrice());
        System.out.println("Discounted Price: $" + calculateDiscount()); // Memanggil metode calculateDiscount
        System.out.println("Stock: " + getStock());
    }

    public void applyStockAdjustment(int adjustment) {
        stock += adjustment;
        System.out.println("Stock adjusted. New stock: " + getStock());
    }

}


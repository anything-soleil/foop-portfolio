public class CoopItem {
    // attributes
    private String name;
    private double price;
    private int stock;
    
    // constructors
    public CoopItem(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
    
    public CoopItem() {}
    
    
    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double newPrice) {
        if (newPrice > 0) {
            this.price = newPrice;
        }
    }
    
    public void setStock(int stock) {
        this.stock = stock;
    }
    
    // Getters
    public String getName() {
        return name;
    }
    
    public double getPrice() {
        return price;
    }
    
    public int getStock() {
        return stock;
    }
    
    
    
    public void showInfo() {
        System.out.printf("Item: %s%nPrice: P%.2f%nStock: %d%n",
        name, price, stock);
    }
    
}
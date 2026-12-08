public abstract class MenuItem {
    private String code;
    private String name;
    private String category;
    private double price;
    private int stock;

    public MenuItem(String code, String name, String category, double price, int stock) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public void reduceStock(int qty) {
        stock -= qty;
    }

    public void displayInfo() {
        System.out.printf("%-5s %-20s %-8s PHP %7.2f   Stock: %d%n",
                code, name, category, price, stock);
    }

    public abstract double computePrice(int qty);
}

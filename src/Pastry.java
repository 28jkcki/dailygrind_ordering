public class Pastry extends MenuItem {
    public Pastry(String code, String name, double price, int stock) {
        super(code, name, "Pastry", price, stock);
    }

    @Override
    public double computePrice(int qty) {
        return getPrice() * qty;
    }

    @Override
    public void displayInfo() {
        System.out.print("[P] ");
        super.displayInfo();
    }
}
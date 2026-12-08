public class BulkDiscount implements Discountable {
    @Override
    public double applyDiscount(double amt) {
        if (amt >= 200) {
            return amt * 0.10;
        }
        return 0;
    }
}
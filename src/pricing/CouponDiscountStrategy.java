package pricing;

// Strategy - fiecare clasa implementeaza o metoda diferita de calcul al pretului
public class CouponDiscountStrategy implements PricingStrategy {

    @Override
    public double applyDiscount(double basePrice) {
        return basePrice - 10;
    }
}

package pricing;

// Strategy - fiecare clasa implementeaza o metoda diferita de calcul al pretului
public class NoDiscountStrategy implements PricingStrategy {

    @Override
    public double applyDiscount(double basePrice) {
        return basePrice;
    }
}

package pricing;

// Strategy - fiecare clasa implementeaza o metoda diferita de calcul al pretului
public interface PricingStrategy {
    double applyDiscount(double basePrice);
}

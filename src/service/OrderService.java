package service;

import factory.MenuItemFactory;
import model.MenuItem;
import pricing.PricingStrategy;

// OrderService foloseste atat Factory (pentru produse), cat si Strategy (pentru reduceri)
public class OrderService {

    private final MenuItemFactory menuItemFactory;
    private PricingStrategy pricingStrategy;

    public OrderService(MenuItemFactory menuItemFactory, PricingStrategy pricingStrategy) {
        this.menuItemFactory = menuItemFactory;
        this.pricingStrategy = pricingStrategy;
    }

    public void setPricingStrategy(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    public double placeOrder(String itemType) {
        MenuItem item = menuItemFactory.createMenuItem(itemType);
        double basePrice = item.getBasePrice();
        double finalPrice = pricingStrategy.applyDiscount(basePrice);

        System.out.println("Comanda: " + item.getName()
                + " | Pret baza: " + basePrice
                + " | Pret final: " + finalPrice);

        return finalPrice;
    }
}

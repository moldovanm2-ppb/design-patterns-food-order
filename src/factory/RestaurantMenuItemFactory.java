package factory;

import model.Burger;
import model.MenuItem;
import model.Pizza;

// Factory Method -  logica de creare a obiectelor MenuItem
public class RestaurantMenuItemFactory extends MenuItemFactory {

    @Override
    public MenuItem createMenuItem(String type) {
        return switch (type.toLowerCase()) {
            case "pizza" -> new Pizza();
            case "burger" -> new Burger();
            default -> throw new IllegalArgumentException("Unknown item type: " + type);
        };
    }
}

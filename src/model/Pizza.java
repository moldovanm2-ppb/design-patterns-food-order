package model;

public class Pizza implements MenuItem {

    @Override
    public String getName() {
        return "Pizza";
    }

    @Override
    public double getBasePrice() {
        return 30.0;
    }
}

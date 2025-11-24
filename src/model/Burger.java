package model;

public class Burger implements MenuItem {

    @Override
    public String getName() {
        return "Burger";
    }

    @Override
    public double getBasePrice() {
        return 25.0;
    }
}

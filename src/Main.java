import factory.MenuItemFactory;
import factory.RestaurantMenuItemFactory;
import pricing.CouponDiscountStrategy;
import pricing.NoDiscountStrategy;
import pricing.PricingStrategy;
import pricing.StudentDiscountStrategy;
import service.OrderService;

public class Main {
    public static void main(String[] args) {

        MenuItemFactory factory = new RestaurantMenuItemFactory();

        // client fara reducere
        PricingStrategy noDiscount = new NoDiscountStrategy();
        OrderService orderService = new OrderService(factory, noDiscount);
        orderService.placeOrder("pizza");

        // client student
        PricingStrategy studentDiscount = new StudentDiscountStrategy();
        orderService.setPricingStrategy(studentDiscount);
        orderService.placeOrder("burger");

        // client cu cupon
        PricingStrategy couponDiscount = new CouponDiscountStrategy();
        orderService.setPricingStrategy(couponDiscount);
        orderService.placeOrder("pizza");
    }
}
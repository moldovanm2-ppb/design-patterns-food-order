package factory;
import model.MenuItem;

public abstract class MenuItemFactory {

    public abstract MenuItem createMenuItem(String type);
}

// Common interface for all menus
interface Menus {
    void showMenu();
}

// Concrete menu classes
class VegMenu implements Menus {
    public void showMenu() {
        System.out.println("Displaying Veg Menu");
    }
}

class NonVegMenu implements Menus {
    public void showMenu() {
        System.out.println("Displaying Non-Veg Menu");
    }
}

class BothMenu implements Menus {
    public void showMenu() {
        System.out.println("Displaying Veg & Non-Veg Menu");
    }
}

// Hotel interface
interface Hotel {
    public Menus getMenus();
}

// Implementations of different restaurants
class NonVegRestaurant implements Hotel {
    public Menus getMenus() {
        return new NonVegMenu();
    }
}

class VegRestaurant implements Hotel {
    public Menus getMenus() {
        return new VegMenu();
    }
}

class VegNonBothRestaurant implements Hotel {
    public Menus getMenus() {
        return new BothMenu();
    }
}

// Facade interface
interface HotelKeeper {
    public VegMenu getVegMenu();
    public NonVegMenu getNonVegMenu();
    public BothMenu getVegNonMenu();
}

// Facade implementation
class HotelKeeperImplementation implements HotelKeeper {

    public VegMenu getVegMenu() {
        Hotel v = new VegRestaurant();
        return (VegMenu) v.getMenus();
    }

    public NonVegMenu getNonVegMenu() {
        Hotel v = new NonVegRestaurant();
        return (NonVegMenu) v.getMenus();
    }

    public BothMenu getVegNonMenu() {
        Hotel v = new VegNonBothRestaurant();
        return (BothMenu) v.getMenus();
    }
}

// Main class
class Main {
    public static void main(String[] args) {
        HotelKeeper keeper = new HotelKeeperImplementation();

        VegMenu v = keeper.getVegMenu();
        NonVegMenu nv = keeper.getNonVegMenu();
        BothMenu both = keeper.getVegNonMenu();

        v.showMenu();
        nv.showMenu();
        both.showMenu();
    }
}
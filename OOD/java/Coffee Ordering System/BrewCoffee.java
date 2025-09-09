public class BrewCoffee implements Drink {
    @Override
    public double getPrice() {
        return 4.5;
    }

    @Override
    public String getDescription() {
        return "Brew Coffee";
    }
}

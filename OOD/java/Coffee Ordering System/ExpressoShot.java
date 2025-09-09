public class EspressoShot extends DrinkDecorator {

    public EspressoShot(Drink baseDrink) {
        super(baseDrink);
    }

    @Override
    public double getPrice() {
        return baseDrink.getPrice() + 0.8;
    }

    @Override
    public String getDescription() {
        return baseDrink.getDescription() + " + Espresso Shot";
    }
}

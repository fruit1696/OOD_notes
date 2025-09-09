public class MilkAlternative extends DrinkDecorator {

    public MilkAlternative(Drink baseDrink) {
        super(baseDrink);
    }

    @Override
    public double getPrice() {
        return baseDrink.getPrice() + 1.8;
    }

    @Override
    public String getDescription() {
        return baseDrink.getDescription() + " + Milk Alternative";
    }
}

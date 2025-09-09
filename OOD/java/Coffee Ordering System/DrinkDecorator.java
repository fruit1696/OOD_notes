public abstract class DrinkDecorator implements Drink {
    protected Drink baseDrink;

    protected DrinkDecorator(Drink baseDrink) {
        this.baseDrink = baseDrink;
    }
}

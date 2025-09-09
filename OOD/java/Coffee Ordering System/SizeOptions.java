import java.util.Map;

public class SizeOption extends DrinkDecorator {
    private final Size size;
    private static final Map<Size, Double> PRICE_MAP = Map.of(
            Size.SMALL, 0.0,
            Size.MEDIUM, 1.5,
            Size.LARGE, 3.0
    );
    private static final Map<Size, String> NAME_MAP = Map.of(
            Size.SMALL, "Small",
            Size.MEDIUM, "Medium",
            Size.LARGE, "Large"
    );

    public SizeOption(Drink baseDrink, Size size) {
        super(baseDrink);
        this.size = size;
    }

    @Override
    public double getPrice() {
        return baseDrink.getPrice() + PRICE_MAP.get(size);
    }

    @Override
    public String getDescription() {
        return baseDrink.getDescription() + " + " + NAME_MAP.get(size);
    }
}

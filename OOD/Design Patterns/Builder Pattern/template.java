// 1. Product - Pizza
class Pizza {
    private String size;
    private String crust;
    private String sauce;
    private java.util.List<String> toppings = new java.util.ArrayList<>();

    public void setSize(String size) { this.size = size; }
    public void setCrust(String crust) { this.crust = crust; }
    public void setSauce(String sauce) { this.sauce = sauce; }
    public void addTopping(String topping) { toppings.add(topping); }

    @Override
    public String toString() {
        return "Pizza: " + size + " size, " + crust + " crust, "
                + "Sauce: " + sauce + ", Toppings: " + toppings;
    }
}

// 2. Builder Interface
interface PizzaBuilder {
    PizzaBuilder setSize(String size);
    PizzaBuilder setCrust(String crust);
    PizzaBuilder setSauce(String sauce);
    PizzaBuilder addTopping(String topping);
    Pizza build();
}

// 3. ConcreteBuilder
class CustomPizzaBuilder implements PizzaBuilder {
    private Pizza pizza;

    public CustomPizzaBuilder() {
        this.pizza = new Pizza();
    }

    public PizzaBuilder setSize(String size) {
        pizza.setSize(size);
        return this;
    }

    public PizzaBuilder setCrust(String crust) {
        pizza.setCrust(crust);
        return this;
    }

    public PizzaBuilder setSauce(String sauce) {
        pizza.setSauce(sauce);
        return this;
    }

    public PizzaBuilder addTopping(String topping) {
        pizza.addTopping(topping);
        return this;
    }

    public Pizza build() {
        return pizza;
    }
}

// 4. Director (optional) - Predefined recipes
class PizzaDirector {
    private PizzaBuilder builder;

    public PizzaDirector(PizzaBuilder builder) {
        this.builder = builder;
    }

    public Pizza makeMargherita() {
        return builder
                .setSize("Medium")
                .setCrust("Thin")
                .setSauce("Tomato")
                .addTopping("Cheese")
                .build();
    }

    public Pizza makePepperoni() {
        return builder
                .setSize("Large")
                .setCrust("Cheese Burst")
                .setSauce("Tomato")
                .addTopping("Cheese")
                .addTopping("Pepperoni")
                .build();
    }
}

// 5. Client
public class Main {
    public static void main(String[] args) {
        PizzaBuilder builder = new CustomPizzaBuilder();
        PizzaDirector director = new PizzaDirector(builder);

        Pizza margherita = director.makeMargherita();
        Pizza pepperoni = director.makePepperoni();

        System.out.println(margherita);
        System.out.println(pepperoni);

        // Fully custom pizza (without Director)
        Pizza custom = new CustomPizzaBuilder()
                .setSize("Small")
                .setCrust("Thick")
                .setSauce("White")
                .addTopping("Mushrooms")
                .addTopping("Olives")
                .build();

        System.out.println(custom);
    }
}

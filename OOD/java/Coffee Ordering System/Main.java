public class Main {
    public static void main(String[] args) {
        Drink order = new HouseCoffee();                  // Base
        order = new SizeOption(order, Size.LARGE);         // Add Large
        order = new EspressoShot(order);                  // Add espresso
        order = new MilkAlternative(order);               // Add milk alt

        System.out.println(order.getDescription());       // House Coffee + Large + Espresso Shot + Milk Alternative
        System.out.printf("Total price: $%.2f%n", order.getPrice());
    }
}

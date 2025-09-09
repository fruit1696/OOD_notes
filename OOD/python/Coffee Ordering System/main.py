from drink import HouseCoffee
from size import Size
from decorators import SizeOption, EspressoShot, MilkAlternative


def main():
    order = HouseCoffee()                 # Base coffee
    order = SizeOption(order, Size.LARGE)  # Add size Large
    order = EspressoShot(order)            # Add espresso shot
    order = MilkAlternative(order)         # Add milk alternative

    print(order.get_description())         # House Coffee + Large + Espresso Shot + Milk Alternative
    print(f"Total price: ${order.get_price():.2f}")  # Total price: $8.10


if __name__ == "__main__":
    main()

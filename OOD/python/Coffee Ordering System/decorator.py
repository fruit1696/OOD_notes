from drink import Drink
from size import Size


class DrinkDecorator(Drink):
    def __init__(self, base_drink: Drink):
        self.base_drink = base_drink


# -------- Size Decorator --------
class SizeOption(DrinkDecorator):
    size_price_map = {
        Size.SMALL: 0.0,
        Size.MEDIUM: 1.5,
        Size.LARGE: 3.0,
    }

    size_name_map = {
        Size.SMALL: "Small",
        Size.MEDIUM: "Medium",
        Size.LARGE: "Large",
    }

    def __init__(self, base_drink: Drink, size: Size):
        super().__init__(base_drink)
        self.size = size

    def get_price(self):
        return self.base_drink.get_price() + self.size_price_map[self.size]

    def get_description(self):
        return f"{self.base_drink.get_description()} + {self.size_name_map[self.size]}"


# -------- Espresso Shot --------
class EspressoShot(DrinkDecorator):
    def get_price(self):
        return self.base_drink.get_price() + 0.8

    def get_description(self):
        return f"{self.base_drink.get_description()} + Espresso Shot"


# -------- Milk Alternative --------
class MilkAlternative(DrinkDecorator):
    def get_price(self):
        return self.base_drink.get_price() + 1.8

    def get_description(self):
        return f"{self.base_drink.get_description()} + Milk Alternative"

from abc import ABC, abstractmethod

class Drink(ABC):
    @abstractmethod
    def get_price(self) -> float:
        pass

    @abstractmethod
    def get_description(self) -> str:
        pass


# ----- Concrete Coffees -----
class HouseCoffee(Drink):
    def get_price(self):
        return 2.5

    def get_description(self):
        return "House Coffee"


class SignatureCoffee(Drink):
    def get_price(self):
        return 3.5

    def get_description(self):
        return "Signature Coffee"


class BrewCoffee(Drink):
    def get_price(self):
        return 4.5

    def get_description(self):
        return "Brew Coffee"

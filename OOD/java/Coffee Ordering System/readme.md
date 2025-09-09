# ☕ Coffee Shop – Decorator Pattern (Java)

This Java project demonstrates the **Decorator Design Pattern** for building coffee orders.

---

##  Files
- `Drink.java` – interface with `getPrice()` & `getDescription()`
- `HouseCoffee`, `SignatureCoffee`, `BrewCoffee` – base drinks
- `DrinkDecorator.java` – abstract decorator
- `SizeOption`, `EspressoShot`, `MilkAlternative` – concrete decorators
- `Size.java` – enum for Small / Medium / Large
- `Main.java` – builds an order and prints result

---

## Run
Compile everything:
```bash
javac *.java

# 1. Product - the object we want to build
class Product:
    def __init__(self):
        self.part_a = None
        self.part_b = None
        self.part_c = None

    def __str__(self):
        return f"Product with: {self.part_a}, {self.part_b}, {self.part_c}"


# 2. Builder Interface - defines steps
class Builder:
    def build_part_a(self): pass
    def build_part_b(self): pass
    def build_part_c(self): pass
    def get_result(self): pass


# 3. ConcreteBuilder - implements steps
class ConcreteBuilder(Builder):
    def __init__(self):
        self.product = Product()

    def build_part_a(self):
        self.product.part_a = "Part A"

    def build_part_b(self):
        self.product.part_b = "Part B"

    def build_part_c(self):
        self.product.part_c = "Part C"

    def get_result(self):
        return self.product


# 4. Director (optional) - controls order
class Director:
    def __init__(self, builder):
        self.builder = builder

    def construct(self):
        self.builder.build_part_a()
        self.builder.build_part_b()
        self.builder.build_part_c()
        return self.builder.get_result()


# 5. Client - uses the builder
if __name__ == "__main__":
    builder = ConcreteBuilder()
    director = Director(builder)
    product = director.construct()
    print(product)

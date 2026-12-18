# Lab Practice 10's shopping list in Python: an Item class whose quantity and price can't be negative
# (checked by @property setters) and a ShoppingList with add_item, display (in id order), remove,
# remove_quantity, total_price and sort_id. The bottom of the file tests each method.
#
# Run (from the CSC-20 folder):
#   cd "Gabriella/Lab12 - Python Review/src"
#   python3 shopping_list.py


class Item:
    def __init__(self, name, quantity, price, item_id):
        self.name = name
        self.id = item_id
        self.quantity = quantity          # goes through the setter below
        self.price = price

    @property
    def quantity(self):                   # getter: item.quantity
        return self._quantity

    @quantity.setter
    def quantity(self, value):            # setter: item.quantity = 5
        if value < 0:
            raise ValueError(f"quantity can't be negative: {value}")
        self._quantity = value

    @property
    def price(self):
        return self._price

    @price.setter
    def price(self, value):
        if value < 0:
            raise ValueError(f"price can't be negative: {value}")
        self._price = value

    def __str__(self):
        return f"#{self.id} {self.name}: quantity {self.quantity}, price ${self.price:.2f}"


class ShoppingList:
    def __init__(self):
        self.items = []

    def find(self, item_id):
        return next((i for i in self.items if i.id == item_id), None)   # first match or None

    def add_item(self, item=None, *, name=None, price=None, item_id=None):
        """add_item(Item) or add_item(name=..., price=..., item_id=...) for quantity 1."""
        if item is None:
            item = Item(name, 1, price, item_id)
        existing = self.find(item.id)
        if existing:
            existing.quantity += item.quantity    # same id: just more of it
        else:
            self.items.append(item)

    def remove(self, item_id):
        item = self.find(item_id)
        if item:
            self.items.remove(item)
        return item is not None

    def remove_quantity(self, item_id, depreciation):
        item = self.find(item_id)
        if item is None or depreciation < 0:
            return False
        if item.quantity - depreciation <= 0:
            self.items.remove(item)               # none left: remove it
        else:
            item.quantity -= depreciation
        return True

    def total_price(self):
        return sum(i.price * i.quantity for i in self.items)

    def sort_id(self):
        self.items.sort(key=lambda i: i.id)       # sort by the id number

    def display(self):
        self.sort_id()
        for item in self.items:
            print("  " + str(item))
        print(f"  Total: ${self.total_price():.2f}")


if __name__ == "__main__":
    cart = ShoppingList()
    cart.add_item(Item("Milk", 2, 3.49, 30))
    cart.add_item(Item("Eggs", 1, 4.99, 10))
    cart.add_item(name="Bread", price=2.79, item_id=20)
    cart.add_item(Item("Apples", 6, 0.75, 40))
    cart.display()                                # id order; total $19.26

    cart.remove_quantity(40, 2)                   # 6 apples -> 4
    cart.remove_quantity(30, 2)                   # milk -> 0, removed
    print("remove(10):", cart.remove(10))         # True
    cart.display()

    try:
        Item("Bad", -1, 1.00, 99)
    except ValueError as e:
        print("Refused:", e)

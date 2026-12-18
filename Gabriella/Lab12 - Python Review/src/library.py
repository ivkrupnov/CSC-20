# Lab Practice 1's Library in Python: a Book class and a Library class that holds a shelf (list) of books.
# check_out() lends a book only if it is available; check_in() puts it back. Shows classes, __init__,
# self, __str__ and lists.
#
# Run (from the CSC-20 folder):
#   cd "Gabriella/Lab12 - Python Review/src"
#   python3 library.py


class Book:
    def __init__(self, title, pages, genre, summary):     # constructor: runs on Book(...)
        self.title = title
        self.pages = pages
        self.genre = genre
        self.summary = summary
        self.available = True                             # every book starts on the shelf

    def __str__(self):                                    # like Java's toString()
        status = "available" if self.available else "checked out"
        return f"{self.title} ({self.genre}, {self.pages} pages) - {status}"


class Library:
    def __init__(self):
        self.shelf = []                                   # a Python list works like an ArrayList

    def add_book(self, book):
        self.shelf.append(book)

    def find(self, title):
        for book in self.shelf:
            if book.title.lower() == title.lower():
                return book
        return None                                       # Python's null

    def check_out(self, title):
        book = self.find(title)
        if book is None:
            print(f"{title} is not found.")
        elif not book.available:
            print(f"{title} is already checked out. Wait until it is returned.")
        else:
            book.available = False
            print(f"You checked out {title}.")

    def check_in(self, title):
        book = self.find(title)
        if book is None or book.available:
            print(f"{title} was not checked out here.")
        else:
            book.available = True
            print(f"{title} is back on the shelf.")

    def display(self):
        for book in self.shelf:
            print("  " + str(book))


if __name__ == "__main__":                                # only runs when this file is run directly
    library = Library()
    library.add_book(Book("Dune", 412, "Science Fiction", "A desert planet and its spice."))
    library.add_book(Book("The Hobbit", 310, "Fantasy", "Bilbo goes on an adventure."))
    library.add_book(Book("Clean Code", 464, "Programming", "How to write readable code."))

    library.display()
    library.check_out("Dune")           # works
    library.check_out("Dune")           # refused: already out
    library.check_in("Dune")            # back on the shelf
    library.check_out("Batman")         # not in the library
    library.display()

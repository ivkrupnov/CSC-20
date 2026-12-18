# Lab Practice 12 - In-class Review

## Resources

- [Pygame documentation](https://www.pygame.org/docs/) (optional)

## Instructions

In-class review (related to assignments):

- Object-Oriented Programming concepts
- Text-to-Speech (TTS) and Speech-to-Text (STT)
- A simple Flask application

Review previous lab practices and try implementing each one in Python.

**Or** look up the Python module Pygame. You do not need to install it, but look over the documentation and make an outline of how you would use the available tools to create a "game" where you move around a cube on screen using the keyboard or mouse. This can just be a mock-up or pseudocode.

Study for your upcoming exam.

## Code

| File | What it does |
| --- | --- |
| [`browser_history.py`](src/browser_history.py) | Lab Practice 7's browser history in Python: two stacks (Python lists with append/pop) for history and future pages. visit() rejects domains without a known ending and clears the future; back/forward move between the stacks; refresh shows the current site and clears the future; delete clears the history. |
| [`cube_game.py`](src/cube_game.py) | Lab Practice 12 option 2: the Pygame "move a cube" game. Arrow keys or WASD move the cube, a mouse click moves it to where you clicked, Esc or closing the window quits. If Pygame isn't installed, it prints the outline (which Pygame tools are used for what) instead, which is the mock-up the lab asks for. |
| [`library.py`](src/library.py) | Lab Practice 1's Library in Python: a Book class and a Library class that holds a shelf (list) of books. check_out() lends a book only if it is available; check_in() puts it back. Shows classes, `__init__`, `self`, `__str__` and lists. |
| [`shopping_list.py`](src/shopping_list.py) | Lab Practice 10's shopping list in Python: an Item class whose quantity and price can't be negative (checked by @property setters) and a ShoppingList with add_item, display (in id order), remove, remove_quantity, total_price and sort_id. The bottom of the file tests each method. |

<!-- vscode-run:start -->
## Run

In the terminal, from the CSC-20 folder:

```sh
cd "Gabriella/Lab12 - Python Review/src"
python3 browser_history.py
python3 cube_game.py
python3 library.py
python3 shopping_list.py
```
<!-- vscode-run:end -->

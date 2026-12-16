# PizzaMenu - HTML, JSON, and XML

The same pizza menu in four files:

| File | What it is |
| --- | --- |
| [pizza_menu.json](pizza_menu.json) | The data: category, currency, and 3 pizzas, each with sizes, toppings, prices, and an image URL |
| [pizza_menu.xml](pizza_menu.xml) | The same data in XML |
| [pizza_menu.html](pizza_menu.html) | A static page with the data typed into the HTML (no JavaScript) |
| [PizzaHTML2ReadsDATA.html](PizzaHTML2ReadsDATA.html) | A page that loads `pizza_menu.json` at run time and renders it, which separates data from presentation |

<!-- vscode-run:start -->
## Run

In the terminal, from the CSC-20 folder:

```sh
open "Mamoun-Phillips/07 - Week 7 - Stacks and Practical Finite State Machines/PizzaMenu - HTML and JSON Example/pizza_menu.html"
cd "Mamoun-Phillips/07 - Week 7 - Stacks and Practical Finite State Machines/PizzaMenu - HTML and JSON Example"
python3 -m http.server 8000
```

Then open <http://localhost:8000/PizzaHTML2ReadsDATA.html>. The JSON page needs the server (browsers block `fetch()` for `file://` pages); the static page does not.
<!-- vscode-run:end -->

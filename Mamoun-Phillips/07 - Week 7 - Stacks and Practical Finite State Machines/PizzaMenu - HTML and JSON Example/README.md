# PizzaMenu - HTML, JSON, and XML

The same pizza menu in four files:

| File | What it is |
| --- | --- |
| [pizza_menu.json](pizza_menu.json) | The data: category, currency, and 3 pizzas, each with sizes, toppings, prices, and an image URL |
| [pizza_menu.xml](pizza_menu.xml) | The same data in XML |
| [pizza_menu.html](pizza_menu.html) | A static page with the data typed into the HTML (no JavaScript) |
| [PizzaHTML2ReadsDATA.html](PizzaHTML2ReadsDATA.html) | A page that loads `pizza_menu.json` at run time and renders it, which separates data from presentation |

<!-- vscode-run:start -->
## Run in VS Code

**Static page (no server needed):** open `pizza_menu.html` in a browser. In VS Code, right-click it and choose **Reveal in Finder** (or **Open with Live Server**).

**Page that reads the JSON:** browsers block `fetch()` for `file://` pages, so serve the folder first.

- **Live Server extension:** right-click `PizzaHTML2ReadsDATA.html` and choose **Open with Live Server**.
- **Terminal** (in this folder):

  ```sh
  python3 -m http.server 8000
  ```

  Then open <http://localhost:8000/PizzaHTML2ReadsDATA.html>. Stop the server with Ctrl+C.

The page fetches `pizza_menu.json`, parses it, and builds one card per pizza with JavaScript. Edit a price in the JSON, reload, and the page changes without touching the HTML.

See also the [VS Code guide](../../VSCODE_GUIDE.md).
<!-- vscode-run:end -->

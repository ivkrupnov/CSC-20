# Linear Regression Home Prices - DocMamounP

[`1_linear_regression1.ipynb`](1_linear_regression1.ipynb) reads the (area, price) pairs in [`homeprices.csv`](homeprices.csv), trains scikit-learn's `LinearRegression` (the line `price = m * area + b` with the smallest squared error), predicts prices for the areas in [`areas.csv`](areas.csv), and writes them to [`prediction.csv`](prediction.csv). The images are the diagrams the notebook shows.

<!-- vscode-run:start -->
## Run

Open the notebook, pick the **.venv** kernel (top right), and click **Run All**. It reads its CSV files from this folder. One-time setup, in the terminal from the CSC-20 folder:

```sh
python3 -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
```
<!-- vscode-run:end -->

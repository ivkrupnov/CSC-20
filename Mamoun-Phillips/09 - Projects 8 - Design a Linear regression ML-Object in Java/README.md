# Projects 8: Design a Linear regression ML-Object in Java

- [ExcelData](ExcelData/) pairs a [Python notebook](ExcelData/ExcelApp1-1.ipynb) with a [workbook](ExcelData/StudentRecords.xlsx). Each run appends three sample student records and displays the rows.
- [CSC 120 - JSON as Object and ML-1.pdf](CSC%20120%20-%20JSON%20as%20Object%20and%20ML-1.pdf) walks through loading JSON records into a DataFrame and training a model to predict grades.
- [DocMamounP](DocMamounP/) contains the [linear regression notebook](DocMamounP/1_linear_regression1.ipynb), data, and diagrams. Run it from that folder to fit a line to [home prices](DocMamounP/homeprices.csv), predict prices for the [listed areas](DocMamounP/areas.csv), and save the results in [prediction.csv](DocMamounP/prediction.csv).

<!-- vscode-run:start -->
## Run in VS Code

Both projects are Jupyter notebooks. Install the **Python** and **Jupyter** extensions first.

1. **File > Open Folder...** and open `DocMamounP` (or `ExcelData`), the folder that holds the notebook and its data files.
2. Install the libraries once in the terminal:
   - `DocMamounP`: `pip install pandas numpy scikit-learn matplotlib`
   - `ExcelData`: `pip install openpyxl`
3. Open the `.ipynb` file, click **Select Kernel** (top right), and choose Python 3.
4. Run the cells top to bottom with Shift+Enter, or click **Run All**. The first cell of each notebook explains what it does.

See also the [VS Code guide](../VSCODE_GUIDE.md).
<!-- vscode-run:end -->

/*
 * server.ts - the same /add web service in TypeScript (Node.js + Express) on port 3000,
 * so the Java client works with it too. GET /add reads the query string; POST /add reads a JSON body.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/2 - Assignments/Web Services - Client and Servers/TypeScript_Node_Express_Server"
 *   npm install
 *   npm start
 */

import express from "express";

const app = express();
const PORT = 3000;
// Parse JSON request bodies into req.body.
app.use(express.json());

// Browser health check: GET /
app.get("/", (_req, res) => {
  res.send("TypeScript / Node.js Web Service is Running!");
});

// GET /add?firstNumber=10&secondNumber=20&comment=Hello
app.get("/add", (req, res) => {
  // Query values are text; Number("abc") is NaN.
  const firstNumber = Number(req.query.firstNumber);
  const secondNumber = Number(req.query.secondNumber);
  // ?? = use this default if the value is missing.
  const comment = String(req.query.comment ?? "");

  // Reject missing values, NaN and Infinity.
  if (req.query.firstNumber === undefined ||
      req.query.secondNumber === undefined ||
      !Number.isFinite(firstNumber) || !Number.isFinite(secondNumber)) {
    res.status(400).json({ error: "Please provide two valid numbers." });
    return;
  }

  // Success: the inputs and their sum, as JSON.
  res.json({ firstNumber, secondNumber, sum: firstNumber + secondNumber, comment });
});

// POST /add: JSON body
app.post("/add", (req, res) => {
  // ?. gives undefined instead of an error when req.body is missing.
  const firstNumber = Number(req.body?.firstNumber);
  const secondNumber = Number(req.body?.secondNumber);
  const comment = String(req.body?.comment ?? "");

  // Same validation as the GET route
  if (req.body?.firstNumber === undefined ||
      req.body?.secondNumber === undefined ||
      !Number.isFinite(firstNumber) || !Number.isFinite(secondNumber)) {
    res.status(400).json({ error: "Please provide two valid numbers." });
    return;
  }

  res.json({ firstNumber, secondNumber, sum: firstNumber + secondNumber, comment });
});

app.listen(PORT, "127.0.0.1", () => {
  console.log(`Server running at http://127.0.0.1:${PORT}`);
});

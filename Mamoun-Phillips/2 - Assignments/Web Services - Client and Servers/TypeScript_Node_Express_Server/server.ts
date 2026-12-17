// =====================================================================================
//  server.ts  -  the same /add web service written in TypeScript with Node.js + Express
// =====================================================================================
//  WHAT THIS PROGRAM DOES
//    Listens on http://127.0.0.1:3000 (same port as the Flask server, so the Java client
//    works with either one):
//      GET  /add?firstNumber=10&secondNumber=20&comment=Hello  -> JSON result
//      POST /add  with a JSON body                             -> JSON result
//    Invalid or missing numbers -> HTTP 400 with {"error": "..."}.
//
//  TERMINAL (from the CSC-20 folder; needs Node.js):
//    cd "Mamoun-Phillips/2 - Assignments/Web Services - Client and Servers/TypeScript_Node_Express_Server"
//    npm install
//    npm start
//  TEST (in a second terminal):
//    curl "http://127.0.0.1:3000/add?firstNumber=10&secondNumber=20&comment=Hello"
// =====================================================================================

// Import the Express web framework
import express from "express";

// Create the application object
const app = express();
// Port number the server listens on
const PORT = 3000;
// Middleware: automatically parse JSON request bodies into req.body
app.use(express.json());

// Browser health check: GET /
app.get("/", (_req, res) => {
  // Send plain text back to the browser
  res.send("TypeScript / Node.js Web Service is Running!");
});

// GET /add?firstNumber=10&secondNumber=20&comment=Hello
app.get("/add", (req, res) => {
  // req.query holds the query-string values as text; Number() converts ("abc" -> NaN)
  const firstNumber = Number(req.query.firstNumber);
  const secondNumber = Number(req.query.secondNumber);
  // ?? = "if missing (null/undefined), use this default instead"
  const comment = String(req.query.comment ?? "");

  // Reject missing values or values that are not real numbers (NaN, Infinity)
  if (req.query.firstNumber === undefined ||
      req.query.secondNumber === undefined ||
      !Number.isFinite(firstNumber) || !Number.isFinite(secondNumber)) {
    // 400 = Bad Request, with an error message as JSON
    res.status(400).json({ error: "Please provide two valid numbers." });
    return;
  }

  // Success: send the inputs and the sum back as JSON (shorthand { firstNumber } = { firstNumber: firstNumber })
  res.json({ firstNumber, secondNumber, sum: firstNumber + secondNumber, comment });
});

// POST /add: JSON body
app.post("/add", (req, res) => {
  // ?. = optional chaining: if req.body is undefined, the result is undefined instead of an error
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

  // Success response
  res.json({ firstNumber, secondNumber, sum: firstNumber + secondNumber, comment });
});

// Start listening; the arrow function runs once the server is ready
app.listen(PORT, "127.0.0.1", () => {
  console.log(`Server running at http://127.0.0.1:${PORT}`);
});

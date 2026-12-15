import express from "express";

const app = express();
const PORT = 3000;
app.use(express.json());

// Browser health check: GET /
app.get("/", (_req, res) => {
  res.send("TypeScript / Node.js Web Service is Running!");
});

// GET /add?firstNumber=10&secondNumber=20&comment=Hello
app.get("/add", (req, res) => {
  const firstNumber = Number(req.query.firstNumber);
  const secondNumber = Number(req.query.secondNumber);
  const comment = String(req.query.comment ?? "");

  if (req.query.firstNumber === undefined ||
      req.query.secondNumber === undefined ||
      !Number.isFinite(firstNumber) || !Number.isFinite(secondNumber)) {
    res.status(400).json({ error: "Please provide two valid numbers." });
    return;
  }

  res.json({ firstNumber, secondNumber, sum: firstNumber + secondNumber, comment });
});

// POST /add: JSON body
app.post("/add", (req, res) => {
  const firstNumber = Number(req.body?.firstNumber);
  const secondNumber = Number(req.body?.secondNumber);
  const comment = String(req.body?.comment ?? "");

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

const express = require("express");
const cors = require("cors");

const app = express();

app.use(cors());
app.use(express.json());

let books = [
  {
    id: 1,
    title: "Effective Java",
    author: "Joshua Bloch"
  },
  {
    id: 2,
    title: "Clean Code",
    author: "Robert Martin"
  }
];

// GET
app.get("/books", (req, res) => {
  res.json(books);
});

// POST
app.post("/books", (req, res) => {
  books.push(req.body);
  res.json({
    message: "Book Added Successfully"
  });
});

// PUT
app.put("/books/:id", (req, res) => {
  const id = parseInt(req.params.id);

  books = books.map(book =>
    book.id === id ? req.body : book
  );

  res.json({
    message: "Book Updated Successfully"
  });
});

// DELETE
app.delete("/books/:id", (req, res) => {
  const id = parseInt(req.params.id);

  books = books.filter(book => book.id !== id);

  res.json({
    message: "Book Deleted Successfully"
  });
});

app.listen(5000, () => {
  console.log("Node Server Running on Port 5000");
});
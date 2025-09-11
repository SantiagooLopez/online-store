const express = require('express');
const cors = require('cors');

const app = express();
app.use(cors());
app.use(express.json());

// Ejemplo de endpoint
app.get('/health', (req, res) => {
  res.json({ status: 'ok', service: 'api-node-ostore' });
});

// Aquí en el futuro: libros por id/nombre/ISBN, compras, etc.
// app.get('/books', ...)

const PORT = process.env.PORT || 3000;
app.listen(PORT, () => {
  console.log(`API Node escuchando en puerto ${PORT}`);
});
/* ===========================
   V2__seed.sql  (FIXED)
   =========================== */

-- Usuarios
INSERT INTO dbo.USERS (email, password_hash, full_name)
VALUES
 ('alice@example.com',  'hash-alice', 'Alice'),
 ('bob@example.com',    'hash-bob',   'Bob');

-- Tarjetas
INSERT INTO dbo.MEMBERSHIP_CARDS (user_id, status, available_amount)
VALUES
 ((SELECT user_id FROM dbo.USERS WHERE email='alice@example.com'), 'ACTIVE', 200.00),
 ((SELECT user_id FROM dbo.USERS WHERE email='bob@example.com'),   'ACTIVE', 100.00);

-- Libros
INSERT INTO dbo.BOOKS (title, author, price, status) VALUES
 ('Clean Architecture',      'Robert C. Martin', 45.00, 'ACTIVE'),
 ('Domain-Driven Design',    'Eric Evans',       55.00, 'ACTIVE'),
 ('Refactoring',             'Martin Fowler',    50.00, 'ACTIVE');

-- Inventario (usa book_id, no id)
INSERT INTO dbo.INVENTORY (book_id, stock)
SELECT book_id,
       CASE title
         WHEN 'Clean Architecture'      THEN 20
         WHEN 'Domain-Driven Design'    THEN 15
         WHEN 'Refactoring'             THEN 10
       END
FROM dbo.BOOKS;

-- Una orden de ejemplo (Alice compra 2 libros)
DECLARE @userId  BIGINT = (SELECT user_id FROM dbo.USERS WHERE email='alice@example.com');
DECLARE @cardId  BIGINT = (SELECT card_id FROM dbo.MEMBERSHIP_CARDS WHERE user_id=@userId);
DECLARE @orderId BIGINT;

INSERT INTO dbo.ORDERS (user_id, card_id, total, status)
VALUES (@userId, @cardId, 0, 'CREATED');

SET @orderId = SCOPE_IDENTITY();

-- Items: 1x DDD + 1x Refactoring (usa book_id)
INSERT INTO dbo.ORDER_ITEMS (order_id, book_id, quantity, unit_price, line_total)
SELECT @orderId, book_id, 1, price, price
FROM dbo.BOOKS
WHERE title='Domain-Driven Design';

INSERT INTO dbo.ORDER_ITEMS (order_id, book_id, quantity, unit_price, line_total)
SELECT @orderId, book_id, 1, price, price
FROM dbo.BOOKS
WHERE title='Refactoring';

-- Recalcular total
UPDATE o
SET o.total = (SELECT SUM(line_total) FROM dbo.ORDER_ITEMS oi WHERE oi.order_id = o.order_id)
FROM dbo.ORDERS o
WHERE o.order_id = @orderId;

-- Movimientos OUT para reservar stock
INSERT INTO dbo.INVENTORY_MOVEMENTS (book_id, order_id, user_id, type, reason, qty)
SELECT oi.book_id, oi.order_id, @userId, 'OUT', 'ORDER', oi.quantity
FROM dbo.ORDER_ITEMS oi
WHERE oi.order_id = @orderId;

-- Simular pago
INSERT INTO dbo.PAYMENTS (order_id, amount, method, status)
VALUES (@orderId, (SELECT total FROM dbo.ORDERS WHERE order_id=@orderId), 'MEMBERSHIP', 'APPROVED');

-- Descontar saldo de la tarjeta (usa card_id)
UPDATE c
SET available_amount = available_amount - (SELECT total FROM dbo.ORDERS WHERE order_id=@orderId),
    updated_at = SYSDATETIME()
FROM dbo.MEMBERSHIP_CARDS c
WHERE c.card_id = @cardId;

-- Descontar inventario
UPDATE i
SET i.stock = i.stock - oi.quantity, i.updated_at = SYSDATETIME()
FROM dbo.INVENTORY i
JOIN dbo.ORDER_ITEMS oi ON oi.book_id = i.book_id
WHERE oi.order_id = @orderId;

-- Marcar orden como pagada
UPDATE dbo.ORDERS SET status='PAID' WHERE order_id=@orderId;

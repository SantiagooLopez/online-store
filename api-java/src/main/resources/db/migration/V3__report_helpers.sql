/* ===========================
   V3__report_helpers.sql
   =========================== */

-- Ventas por día (solo órdenes pagadas)
DROP VIEW IF EXISTS dbo.vw_ventas_por_dia;
GO
CREATE VIEW dbo.vw_ventas_por_dia AS
SELECT
  CONVERT(date, o.created_at) AS dia,
  SUM(o.total)                AS totalDia,
  COUNT(*)                    AS ordenes
FROM dbo.ORDERS o
WHERE o.status = 'PAID'
GROUP BY CONVERT(date, o.created_at);
GO

-- Top libros por cantidad vendida (solo órdenes pagadas)
DROP VIEW IF EXISTS dbo.vw_top_libros;
GO
CREATE VIEW dbo.vw_top_libros AS
SELECT
  oi.book_id,
  b.title,
  SUM(oi.quantity) AS qty
FROM dbo.ORDER_ITEMS oi
JOIN dbo.ORDERS o   ON o.order_id = oi.order_id
JOIN dbo.BOOKS  b   ON b.book_id  = oi.book_id
WHERE o.status = 'PAID'
GROUP BY oi.book_id, b.title;
GO

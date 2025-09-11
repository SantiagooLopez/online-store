/* ===========================
   V1__schema.sql  (SQL Server)
   =========================== */

-- USERS
IF OBJECT_ID('dbo.USERS', 'U') IS NULL
BEGIN
  CREATE TABLE dbo.USERS (
      user_id        BIGINT IDENTITY(1,1) PRIMARY KEY,
      email          VARCHAR(255) NOT NULL UNIQUE,
      password_hash  VARCHAR(255) NOT NULL,
      full_name      VARCHAR(255) NULL,
      status         VARCHAR(20)  NOT NULL DEFAULT 'ACTIVE',
      created_at     DATETIME2(3) NOT NULL DEFAULT SYSDATETIME()
  );
END;

-- MEMBERSHIP_CARDS
IF OBJECT_ID('dbo.MEMBERSHIP_CARDS', 'U') IS NULL
BEGIN
  CREATE TABLE dbo.MEMBERSHIP_CARDS (
      card_id          BIGINT IDENTITY(1,1) PRIMARY KEY,
      user_id          BIGINT      NOT NULL,
      status           VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
      available_amount DECIMAL(18,2) NOT NULL DEFAULT (0),
      created_at       DATETIME2(3) NOT NULL DEFAULT SYSDATETIME(),
      updated_at       DATETIME2(3) NULL,

      CONSTRAINT FK_CARD_USER
        FOREIGN KEY (user_id) REFERENCES dbo.USERS(user_id) ON DELETE CASCADE
  );

  CREATE INDEX IX_MEMBERSHIP_CARDS_USER ON dbo.MEMBERSHIP_CARDS(user_id);
END;

-- BOOKS
IF OBJECT_ID('dbo.BOOKS', 'U') IS NULL
BEGIN
  CREATE TABLE dbo.BOOKS (
      book_id     BIGINT IDENTITY(1,1) PRIMARY KEY,
      title       VARCHAR(255) NOT NULL,
      author      VARCHAR(255) NULL,
      isbn        VARCHAR(50)  NULL,
      category    VARCHAR(100) NULL,
      description NVARCHAR(MAX) NULL,
      price       DECIMAL(18,2) NOT NULL,
      status      VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
      created_at  DATETIME2(3) NOT NULL DEFAULT SYSDATETIME(),
      updated_at  DATETIME2(3) NULL
  );
END;

-- INVENTORY
IF OBJECT_ID('dbo.INVENTORY', 'U') IS NULL
BEGIN
  CREATE TABLE dbo.INVENTORY (
      book_id     BIGINT      NOT NULL PRIMARY KEY,
      stock       INT         NOT NULL DEFAULT (0),
      updated_at  DATETIME2(3) NOT NULL DEFAULT SYSDATETIME(),

      CONSTRAINT FK_INV_BOOK
        FOREIGN KEY (book_id) REFERENCES dbo.BOOKS(book_id) ON DELETE CASCADE
  );
END;

-- ORDERS
IF OBJECT_ID('dbo.ORDERS', 'U') IS NULL
BEGIN
  CREATE TABLE dbo.ORDERS (
      order_id    BIGINT IDENTITY(1,1) PRIMARY KEY,
      user_id     BIGINT      NOT NULL,
      card_id     BIGINT      NULL,
      total       DECIMAL(18,2) NOT NULL DEFAULT (0),
      status      VARCHAR(20)  NOT NULL DEFAULT 'CREATED',
      created_at  DATETIME2(3) NOT NULL DEFAULT SYSDATETIME(),

      CONSTRAINT FK_ORD_USER FOREIGN KEY (user_id) REFERENCES dbo.USERS(user_id),
      CONSTRAINT FK_ORD_CARD FOREIGN KEY (card_id) REFERENCES dbo.MEMBERSHIP_CARDS(card_id)
  );

  CREATE INDEX IX_ORDERS_CREATED_AT ON dbo.ORDERS(created_at);
  CREATE INDEX IX_ORDERS_USER       ON dbo.ORDERS(user_id);
END;

-- ORDER_ITEMS
IF OBJECT_ID('dbo.ORDER_ITEMS', 'U') IS NULL
BEGIN
  CREATE TABLE dbo.ORDER_ITEMS (
      id          BIGINT IDENTITY(1,1) PRIMARY KEY,
      order_id    BIGINT      NOT NULL,
      book_id     BIGINT      NOT NULL,
      quantity    INT         NOT NULL,
      unit_price  DECIMAL(18,2) NOT NULL,
      line_total  DECIMAL(18,2) NOT NULL,

      CONSTRAINT FK_OI_ORDER FOREIGN KEY (order_id) REFERENCES dbo.ORDERS(order_id) ON DELETE CASCADE,
      CONSTRAINT FK_OI_BOOK  FOREIGN KEY (book_id)  REFERENCES dbo.BOOKS(book_id)
  );

  CREATE INDEX IX_OI_ORDER ON dbo.ORDER_ITEMS(order_id);
  CREATE INDEX IX_OI_BOOK  ON dbo.ORDER_ITEMS(book_id);
END;

-- INVENTORY_MOVEMENTS
IF OBJECT_ID('dbo.INVENTORY_MOVEMENTS', 'U') IS NULL
BEGIN
  CREATE TABLE dbo.INVENTORY_MOVEMENTS (
      id         BIGINT IDENTITY(1,1) PRIMARY KEY,
      book_id    BIGINT      NOT NULL,
      order_id   BIGINT      NULL,
      user_id    BIGINT      NULL,
      type       VARCHAR(10) NOT NULL,       -- IN | OUT
      reason     VARCHAR(30) NOT NULL,       -- ORDER | MANUAL | REFUND | STOCK_ADJ ...
      qty        INT         NOT NULL,
      created_at DATETIME2(3) NOT NULL DEFAULT SYSDATETIME(),

      CONSTRAINT FK_IM_BOOK  FOREIGN KEY (book_id)  REFERENCES dbo.BOOKS(book_id),
      CONSTRAINT FK_IM_ORDER FOREIGN KEY (order_id) REFERENCES dbo.ORDERS(order_id),
      CONSTRAINT FK_IM_USER  FOREIGN KEY (user_id)  REFERENCES dbo.USERS(user_id),
      CONSTRAINT CK_IM_TYPE  CHECK (type IN ('IN','OUT'))
  );

  CREATE INDEX IX_IM_BOOK_CREATED ON dbo.INVENTORY_MOVEMENTS(book_id, created_at);
END;

-- PAYMENTS
IF OBJECT_ID('dbo.PAYMENTS', 'U') IS NULL
BEGIN
  CREATE TABLE dbo.PAYMENTS (
      payment_id   BIGINT IDENTITY(1,1) PRIMARY KEY,
      order_id     BIGINT       NOT NULL,
      amount       DECIMAL(18,2) NOT NULL,
      method       VARCHAR(30)   NOT NULL,
      status       VARCHAR(20)   NOT NULL DEFAULT 'APPROVED',
      external_ref VARCHAR(100)  NULL,
      created_at   DATETIME2(3)  NOT NULL DEFAULT SYSDATETIME(),

      CONSTRAINT FK_PAY_ORDER FOREIGN KEY (order_id) REFERENCES dbo.ORDERS(order_id) ON DELETE CASCADE
  );

  CREATE INDEX IX_PAY_ORDER   ON dbo.PAYMENTS(order_id);
  CREATE INDEX IX_PAY_CREATED ON dbo.PAYMENTS(created_at);
END;

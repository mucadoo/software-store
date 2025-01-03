CREATE TABLE CUSTOMER
(
    customer_id BIGINT       NOT NULL PRIMARY KEY GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
    name        VARCHAR(255) NOT NULL,
    phone       VARCHAR(20)  NOT NULL,
    email       VARCHAR(255),
    tax_id      VARCHAR(20)  NOT NULL
);

CREATE TABLE "USER"
(
    user_id  BIGINT       NOT NULL PRIMARY KEY GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
    name     VARCHAR(255) NOT NULL,
    email    VARCHAR(255) NOT NULL,
    username VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL
);

CREATE TABLE PRODUCT
(
    product_id  BIGINT        NOT NULL PRIMARY KEY GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
    name        VARCHAR(255)  NOT NULL,
    description VARCHAR(255),
    price       DECIMAL(5, 2) NOT NULL
);

CREATE TABLE PAYMENT_METHOD
(
    payment_method_id BIGINT NOT NULL PRIMARY KEY GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
    name              VARCHAR(255)
);

CREATE TABLE "ORDER"
(
    order_id          BIGINT NOT NULL PRIMARY KEY GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
    customer_id       BIGINT NOT NULL,
    order_date        TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    payment_method_id BIGINT,
    pickup_date      TIMESTAMP,
    active            BOOLEAN   DEFAULT TRUE,
    FOREIGN KEY (customer_id) REFERENCES "CUSTOMER" (customer_id),
    FOREIGN KEY (payment_method_id) REFERENCES "PAYMENT_METHOD" (payment_method_id)
);

CREATE TABLE ORDER_ITEM
(
    order_id   BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    quantity   INT,
    FOREIGN KEY (order_id) REFERENCES "ORDER" (order_id),
    FOREIGN KEY (product_id) REFERENCES PRODUCT (product_id)
);

CREATE TABLE STOCK
(
    product_id BIGINT NOT NULL,
    quantity   INT,
    FOREIGN KEY (product_id) REFERENCES PRODUCT (product_id)
);

INSERT INTO "USER" (name, email, username, password)
VALUES ('Samuel Giordano', 'samuelgiordano@live.com', 'giordano', '7268');
INSERT INTO "USER" (name, email, username, password)
VALUES ('John', 'john@live.com', 'john', '1234');
INSERT INTO CUSTOMER (name, phone, email, tax_id)
VALUES ('Joca Boboca', '9999-9999', 'jocaboboca@ocas.com', '12345678905');
INSERT INTO CUSTOMER (name, phone, email, tax_id)
VALUES ('Maria Bobinha', '9999-9999', 'mariabobinha@inha.com', '12345678905');
INSERT INTO PRODUCT (name, description, price)
VALUES ('Windows 8', 'Microsoft Operating System', 100.00);
INSERT INTO STOCK (product_id, quantity)
VALUES ((SELECT MAX(product_id) FROM PRODUCT), 4);
INSERT INTO PRODUCT (name, description, price)
VALUES ('Office 2016', 'Microsoft Utility Pack', 60.00);
INSERT INTO STOCK (product_id, quantity)
VALUES ((SELECT MAX(product_id) FROM PRODUCT), 3);
INSERT INTO PRODUCT (name, description, price)
VALUES ('Acrobat DC', 'Adobe PDF Editor and Viewer', 80.00);
INSERT INTO STOCK (product_id, quantity)
VALUES ((SELECT MAX(product_id) FROM PRODUCT), 2);
INSERT INTO PAYMENT_METHOD (name)
VALUES ('Cash');
INSERT INTO PAYMENT_METHOD (name)
VALUES ('Card');
INSERT INTO PAYMENT_METHOD (name)
VALUES ('Check');

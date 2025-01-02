CREATE DATABASE SW_STORE;
USE SW_STORE;

CREATE TABLE CLIENTE (
    id_cliente BIGINT NOT NULL PRIMARY KEY GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
    nome VARCHAR(255) NOT NULL,
    telefone VARCHAR(20) NOT NULL, 
    email VARCHAR(255),
    cpf_cnpj VARCHAR(20) NOT NULL    
);

CREATE TABLE USUARIO (
    id_usuario BIGINT NOT NULL PRIMARY KEY GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
    nome VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    login VARCHAR(255) NOT NULL,
    senha VARCHAR(255) NOT NULL
);

CREATE TABLE PRODUTO (
    id_produto BIGINT NOT NULL PRIMARY KEY GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
    nome VARCHAR(255) NOT NULL,
    descricao VARCHAR(255),
    preco DECIMAL(5,2) NOT NULL
);

CREATE TABLE FORMA_PAGAMENTO (
    id_forma_pagamento BIGINT NOT NULL PRIMARY KEY GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
    nome VARCHAR(255)
);

CREATE TABLE PEDIDO (
    id_pedido BIGINT NOT NULL PRIMARY KEY GENERATED ALWAYS AS IDENTITY (START WITH 1, INCREMENT BY 1),
    id_cliente BIGINT NOT NULL,
    FOREIGN KEY (id_cliente) REFERENCES CLIENTE(id_cliente),
    data_realizado TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    id_forma_pagamento BIGINT,
    FOREIGN KEY (id_forma_pagamento) REFERENCES FORMA_PAGAMENTO(id_forma_pagamento),
    data_retirado TIMESTAMP,
    ativo BOOLEAN DEFAULT TRUE
);

CREATE TABLE ITEM_PEDIDO (
    id_pedido BIGINT NOT NULL,   
    id_produto BIGINT NOT NULL,
    FOREIGN KEY (id_pedido) REFERENCES PEDIDO(id_pedido),
    FOREIGN KEY (id_produto) REFERENCES PRODUTO(id_produto),
    quantidade INT
);

CREATE TABLE ESTOQUE (
    id_produto BIGINT NOT NULL,
    quantidade INT,
    FOREIGN KEY(id_produto) REFERENCES PRODUTO(id_produto)
);

INSERT INTO USUARIO (nome, email, login, senha) VALUES ('Samuel Giordano', 'samuelgiordano@live.com', 'giordano', '7268');
INSERT INTO USUARIO (nome, email, login, senha) VALUES ('Joao', 'joao@live.com', 'joao', '1234');
INSERT INTO CLIENTE (nome, telefone, email, cpf_cnpj) VALUES('Joca Boboca', '9999-9999', 'jocaboboca@ocas.com', '12345678905');
INSERT INTO CLIENTE (nome, telefone, email, cpf_cnpj) VALUES('Maria Bobinha', '9999-9999', 'mariabobinha@inha.com', '12345678905');
INSERT INTO PRODUTO (nome, descricao, preco) VALUES('Windows 8', 'Sistema Operacional da Microsoft', 100.00);
INSERT INTO ESTOQUE (id_produto, quantidade) VALUES((SELECT MAX(id_produto) FROM produto), 4);
INSERT INTO PRODUTO (nome, descricao, preco) VALUES('Office 2016', 'Pacote de utilitários da Microsoft', 60.00);
INSERT INTO ESTOQUE (id_produto, quantidade) VALUES((SELECT MAX(id_produto) FROM produto), 3);
INSERT INTO PRODUTO (nome, descricao, preco) VALUES('Acrobat DC', 'Editor e visualizador de PDF da Adobe', 80.00);
INSERT INTO ESTOQUE (id_produto, quantidade) VALUES((SELECT MAX(id_produto) FROM produto), 2);
INSERT INTO FORMA_PAGAMENTO (nome) VALUES ('Dinheiro');
INSERT INTO FORMA_PAGAMENTO (nome) VALUES ('Cartão');
INSERT INTO FORMA_PAGAMENTO (nome) VALUES ('Cheque');
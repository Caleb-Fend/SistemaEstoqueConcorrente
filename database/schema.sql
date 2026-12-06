CREATE TABLE produto(
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(255),
    preco  NUMERIC(10, 2) NOT NULL,
    quantidade  INTEGER NOT NULL DEFAULT 0,

    CONSTRAINT  chk_produto_preco
                    CHECK ( preco >= 0 ),
    CONSTRAINT chk_produto_quantidade
                    CHECK ( quantidade >= 0 )
);

CREATE TABLE movimentacao(
    id  INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    produto_id INTEGER NOT NULL,
    tipo VARCHAR(10) NOT NULL,
    quantidade INTEGER NOT NULL,
    data_movimentacao TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_movimentacao_produto
    FOREIGN KEY (produto_id)
    REFERENCES produto(id)
    ON DELETE RESTRICT,

    CONSTRAINT chk_movimentacao_tipo
        CHECK (tipo IN ('VENDA', 'ENTRADA')),

    CONSTRAINT chk_movimentacao_quantidade
        CHECK (quantidade > 0)
);
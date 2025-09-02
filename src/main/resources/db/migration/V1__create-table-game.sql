CREATE TABLE IF NOT EXISTS Game (
    id bigint not null auto_increment,
    nome VARCHAR(255) NOT NULL,
    preco DOUBLE PRECISION NOT NULL,
    disponivel BOOLEAN NOT NULL,
    tamanho VARCHAR(50) NOT NULL,
    estilo VARCHAR(50) NOT NULL,

    primary Key(id)
    );

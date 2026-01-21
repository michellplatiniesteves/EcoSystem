CREATE TABLE public.tb_usuarios (
  id SERIAL NOT NULL,
  nome varchar(255) DEFAULT NULL,
  email varchar(255) DEFAULT NULL,
  senha varchar(255) DEFAULT NULL,
  cpf varchar(255) DEFAULT NULL,
  data_criacao timestamp(6) without time zone,
  PRIMARY KEY (id)
);
  ALTER TABLE public.tb_usuarios
    ADD CONSTRAINT  uk_usuarios_email UNIQUE (email),
    ADD CONSTRAINT  uk_usuarios_senha UNIQUE (senha);

CREATE TABLE public.tb_produtos (
  id SERIAL NOT NULL,
  nome varchar(255) DEFAULT NULL,
  descricao varchar(255) DEFAULT NULL,
  preco varchar(255) DEFAULT NULL,
  quantidade_estoque varchar(255) DEFAULT NULL,
  urlImagem varchar(255) DEFAULT NULL,
  categoria integer NOT NULL,
  PRIMARY KEY (id)
);

CREATE TABLE public.tb_categorias (
  id SERIAL NOT NULL,
  nome varchar(255) DEFAULT NULL,
  PRIMARY KEY (id)
);
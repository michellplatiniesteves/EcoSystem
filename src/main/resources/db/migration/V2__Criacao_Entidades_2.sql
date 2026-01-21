CREATE TABLE public.tb_roles (
  id SERIAL NOT NULL,
  role varchar(255) DEFAULT NULL,
  PRIMARY KEY (id)
);
﻿CREATE TABLE public.usuarios_roles (
  id_usuario bigint NOT NULL,
  id_roles bigint NOT NULL,
  PRIMARY KEY (id_usuario,id_roles),
  CONSTRAINT fk_user_permission FOREIGN KEY (id_usuario) REFERENCES tb_usuarios (id),
  CONSTRAINT fk_user_permission_permission FOREIGN KEY (id_roles) REFERENCES tb_roles(id)
);
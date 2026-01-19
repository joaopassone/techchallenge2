INSERT INTO tipos_usuario (nome_tipo_usuario) VALUES
  ('Dono de Restaurante'),
  ('Cliente');

INSERT INTO usuarios (id,email,nome,tipo_usuario_id) VALUES
  (X'3ec68a6bf5ea4985b7b86ab86fe754ec','joao@example.com','Joao',1),
  (X'7854e52657b14fc0b8878bbf332203cb','debora@example.com','Lindeza',2);
  
INSERT INTO restaurantes (endereco,horario_funcionamento,nome,tipo_cozinha,dono_restaurante_id) VALUES
  ('Rua Carlos Webber, 25','Das 09h00 às 22h00','Beiruttino','Árabe',X'3ec68a6bf5ea4985b7b86ab86fe754ec'),
  ('Rua Consolação, 2500','Das 11h00 às 15h00','Bar do João','Brasileira',X'3ec68a6bf5ea4985b7b86ab86fe754ec');

INSERT INTO itens_cardapio (descricao,disponibilidade_apenas_restaurante,foto,nome,preco) VALUES
  ('Arroz, Feijão, Banana Frita, Couve e Costela','S','www.virado.com/virado','Virado a Paulista',53.90),
	('Pudim delicioso','N','www.pudim.com/pudim.jpg','Pudim',23.99);

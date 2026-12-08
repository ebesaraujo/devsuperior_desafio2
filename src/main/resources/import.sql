INSERT INTO tb_category(description) VALUES ('Curso');
INSERT INTO tb_category(description) VALUES ('Oficina');

INSERT INTO tb_participant (name, email) VALUES ('José Silva', 'jose@gmail.com');
INSERT INTO tb_participant (name, email) VALUES ('Tiago farias', 'tiago@gmail.com');
INSERT INTO tb_participant (name, email) VALUES ('Maria do Rosário', 'maria@gmail.com');
INSERT INTO tb_participant (name, email) VALUES ('Teresa Silva', 'teresa@gmail.com');

INSERT INTO tb_activity (name, description, price, category_id) VALUES ('Curso de HTML', 'Aprenda HTML de forma prática', 80.00, 1);
INSERT INTO tb_activity (name, description, price, category_id) VALUES ('Oficina de GITHUB', 'Controle versões de seus projetos', 50.00, 2);

INSERT INTO tb_bloco(name) VALUES ('B1');
INSERT INTO tb_bloco(name) VALUES ('B2');
INSERT INTO tb_bloco(name) VALUES ('B3');

INSERT INTO tb_activity_bloco (activity_id, bloco_id, start, finish) VALUES (1, 1, TIMESTAMP WITH TIME ZONE '2017-09-25T08:00:00Z', TIMESTAMP WITH TIME ZONE '2017-09-25T11:00:00Z');
INSERT INTO tb_activity_bloco (activity_id, bloco_id, start, finish) VALUES (2, 2, TIMESTAMP WITH TIME ZONE '2017-09-25T14:00:00Z', TIMESTAMP WITH TIME ZONE '2017-09-25T18:00:00Z');
INSERT INTO tb_activity_bloco (activity_id, bloco_id, start, finish) VALUES (2, 3, TIMESTAMP WITH TIME ZONE '2017-09-26T08:00:00Z', TIMESTAMP WITH TIME ZONE '2017-09-26T11:00:00Z');


INSERT INTO tb_activity_participant (activity_id, participant_id) VALUES (1, 1);
INSERT INTO tb_activity_participant (activity_id, participant_id) VALUES (1, 2);
INSERT INTO tb_activity_participant (activity_id, participant_id) VALUES (1, 3);
INSERT INTO tb_activity_participant (activity_id, participant_id) VALUES (2, 3);
INSERT INTO tb_activity_participant (activity_id, participant_id) VALUES (2, 4);
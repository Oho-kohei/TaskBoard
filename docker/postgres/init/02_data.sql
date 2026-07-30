INSERT INTO categories (name) VALUES
('仕事'),
('プライベート'),
('勉強');

INSERT INTO tasks
(title, description, category_id, priority, status, due_date)
VALUES
('Spring Boot学習','Docker環境構築',3,'HIGH','TODO',CURRENT_DATE + 7),

('画面作成','一覧画面を作る',1,'MEDIUM','IN_PROGRESS',CURRENT_DATE + 3),

('買い物','牛乳を買う',2,'LOW','DONE',CURRENT_DATE - 1),

('SQL復習','JOINを復習する',3,'HIGH','TODO',CURRENT_DATE + 5),

('読書','Spring Boot本を読む',2,'LOW','TODO',CURRENT_DATE + 10);
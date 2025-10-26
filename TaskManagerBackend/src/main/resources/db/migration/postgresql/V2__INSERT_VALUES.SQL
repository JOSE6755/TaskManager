INSERT INTO user_roles(role) VALUES ('ADMIN'),('USER');

INSERT INTO project_roles(role) VALUES ('OWNER'), ('DEV'), ('MANAGER'), ('QA'), ('VIEWER');

INSERT INTO priority(priority,color) VALUES ('HIGH','#FF0000'), ('MEDIUM','#FFFF00'), ('LOW','#00FF00');

INSERT INTO states(state) VALUES('PENDING'), ('ONGOING'), ('TESTING'), ('BLOCKED'), ('DONE');

INSERT INTO users (user_name,email,password,creation_date,user_role_id) VALUES ('admin','admin@gmail.com','admin','2025-10-22 21:53:12',1),
                  ('user','user@gmail.com','user','2025-10-22 21:53:12',2);
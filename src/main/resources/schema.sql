DROP TABLE IF EXISTS users;

CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50),
    password VARCHAR(50),
    role VARCHAR(20)
);

INSERT INTO users(username, password, role)
VALUES
('admin', 'admin123', 'ADMIN'),
('student', 'student123', 'USER');

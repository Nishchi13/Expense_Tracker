CREATE DATABASE expense_db;
USE expense_db;
CREATE TABLE expenses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    amount DOUBLE,
    category VARCHAR(50),
    description VARCHAR(100),
    expense_date DATE DEFAULT (CURRENT_DATE)
);

CREATE TABLE budget (
    id INT PRIMARY KEY,
    amount DOUBLE
);

INSERT INTO budget VALUES (1, 0);

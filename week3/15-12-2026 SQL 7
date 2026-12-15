-- RDBMS Basics: Tables, Keys, Constraints, and When to Pick an RDBMS

-- Choose a Relational Database (MySQL, PostgreSQL) when:
-- * Data fits cleanly into structured tables with rows and columns
-- * Relationships across tables matter (members -> invoices)
-- * Financial or booking transactions need strict ACID safety

-- Parent table with Primary Key and column rules
CREATE TABLE members (
    member_id   INT PRIMARY KEY,
    member_name VARCHAR(80) NOT NULL,
    email       VARCHAR(100) UNIQUE NOT NULL,
    age         INT CHECK (age >= 16),
    plan        VARCHAR(20) DEFAULT 'BASIC'
);

-- Child table linked via Foreign Key
CREATE TABLE invoices (
    invoice_id INT PRIMARY KEY,
    member_id  INT NOT NULL,
    total      DECIMAL(10, 2) NOT NULL CHECK (total > 0),
    FOREIGN KEY (member_id) REFERENCES members(member_id)
);

INSERT INTO members (member_id, member_name, email, age)
VALUES (101, 'Karthik Rao', 'karthik@mail.com', 25);

INSERT INTO invoices (invoice_id, member_id, total)
VALUES (5001, 101, 499.00);

SELECT m.member_name, m.plan, i.invoice_id, i.total
FROM members m
JOIN invoices i ON m.member_id = i.member_id;
-- Normalization (1NF to 3NF): removing repeating groups and duplicate columns

-- Raw Unnormalized Table (Avoid):
-- emp_id | emp_name | skills         | office_city | office_floor
-- 10     | Sneha    | Java, Docker   | Pune        | 4th Floor

-- 1NF: Each cell stores a single atomic value (no comma lists)
CREATE TABLE employees_1nf (
    emp_id INT,
    name   VARCHAR(80),
    skill  VARCHAR(40),
    PRIMARY KEY (emp_id, skill)
);

INSERT INTO employees_1nf VALUES (10, 'Sneha', 'Java'), (10, 'Sneha', 'Docker');

-- 2NF: Remove partial dependencies (every non-key column depends on the full key)
CREATE TABLE employees_2nf (
    emp_id INT PRIMARY KEY,
    name   VARCHAR(80) NOT NULL
);

CREATE TABLE employee_skills_2nf (
    emp_id INT,
    skill  VARCHAR(40),
    PRIMARY KEY (emp_id, skill),
    FOREIGN KEY (emp_id) REFERENCES employees_2nf(emp_id)
);

-- 3NF: Remove transitive dependencies (office_floor depends on office_id, not emp_id)
CREATE TABLE offices_3nf (
    office_id INT PRIMARY KEY,
    city      VARCHAR(50) NOT NULL,
    floor_no  INT NOT NULL
);

CREATE TABLE employees_3nf (
    emp_id    INT PRIMARY KEY,
    name      VARCHAR(80) NOT NULL,
    office_id INT NOT NULL,
    FOREIGN KEY (office_id) REFERENCES offices_3nf(office_id)
);

INSERT INTO offices_3nf VALUES (1, 'Pune', 4);
INSERT INTO employees_3nf VALUES (10, 'Sneha', 1);

SELECT e.emp_id, e.name, o.city, o.floor_no
FROM employees_3nf e
JOIN offices_3nf o ON e.office_id = o.office_id;
-- Create schema company
CREATE SCHEMA IF NOT EXISTS company;

-- Create table supervisors
CREATE TABLE IF NOT EXISTS company.supervisors
(
    id            SERIAL PRIMARY KEY,
    name          VARCHAR(100)   NOT NULL,
    title         VARCHAR(100)   NOT NULL,
    salary        NUMERIC(12, 2) NOT NULL,
    hire_date     DATE           NOT NULL,
    subordinantes INT            NOT NULL
);

-- Insert 20 supervisors
INSERT INTO company.supervisors (name, title, salary, hire_date, subordinantes)
VALUES ('John Miller', 'Senior Supervisor', 92000.00, '2015-03-12', 8),
       ('Emily Johnson', 'Operations Supervisor', 88000.00, '2016-07-22', 6),
       ('Michael Smith', 'Team Supervisor', 86000.00, '2017-01-15', 5),
       ('Sarah Davis', 'Shift Supervisor', 83000.00, '2018-05-10', 4),
       ('David Wilson', 'Department Supervisor', 95000.00, '2014-11-30', 10),
       ('Olivia Brown', 'Production Supervisor', 87000.00, '2019-02-18', 5),
       ('James Taylor', 'Quality Supervisor', 91000.00, '2016-10-05', 7),
       ('Sophia Anderson', 'Senior Supervisor', 94000.00, '2015-06-14', 9),
       ('Benjamin Thomas', 'Logistics Supervisor', 89000.00, '2017-08-21', 6),
       ('Ava Martinez', 'Operations Supervisor', 88000.00, '2020-03-03', 4),
       ('William Harris', 'Team Supervisor', 82000.00, '2018-01-27', 3),
       ('Isabella Clark', 'Shift Supervisor', 81000.00, '2019-09-12', 2),
       ('Ethan Lewis', 'Department Supervisor', 93000.00, '2014-05-19', 10),
       ('Mia Walker', 'Production Supervisor', 85000.00, '2017-12-07', 5),
       ('Alexander Hall', 'Quality Supervisor', 90000.00, '2016-03-23', 6),
       ('Charlotte Allen', 'Senior Supervisor', 96000.00, '2013-10-02', 11),
       ('Daniel Young', 'Logistics Supervisor', 87000.00, '2018-04-16', 4),
       ('Amelia King', 'Operations Supervisor', 86000.00, '2019-11-08', 3),
       ('Matthew Wright', 'Team Supervisor', 83000.00, '2020-01-29', 2),
       ('Harper Scott', 'Shift Supervisor', 82000.00, '2021-06-17', 1);

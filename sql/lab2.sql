CREATE TABLE department (
                            department_id INT AUTO_INCREMENT PRIMARY KEY,
                            name VARCHAR(100) NOT NULL,
                            office_location VARCHAR(100)
);

CREATE TABLE employee (
                          employee_id INT AUTO_INCREMENT PRIMARY KEY,
                          first_name VARCHAR(50) NOT NULL,
                          last_name VARCHAR(50) NOT NULL,
                          email_address VARCHAR(100) NOT NULL UNIQUE,
                          employment_date DATE,
                          department_id INT NOT NULL,
                          FOREIGN KEY (department_id) references department(department_id)
);

CREATE TABLE access_card (
                             card_id INT AUTO_INCREMENT PRIMARY KEY,
                             card_number VARCHAR(20) NOT NULL UNIQUE,
                             issue_date DATE,
                             valid_date DATE,
                             employee_id INT NOT NULL  UNIQUE,
                             FOREIGN KEY (employee_id) references employee(employee_id)
);


INSERT INTO department (department_id, name, office_location)
VALUES (1, 'Sales', 'Stockholm'),
       (2, 'IT', 'Göteborg'),
       (3, 'HR', 'Malmö');

INSERT INTO employee (employee_id, first_name, last_name, email_address, employment_date, department_id)
VALUES (1, 'Anna', 'Bee', 'anna@gmail.com', '2020-03-15', 1),
       (2, 'Erik', 'Lind', 'erik@gmail.com', '2021-06-01', 1),
       (3, 'Sara', 'Brown', 'sara@gmail.com', '2019-11-20', 2),
       (4, 'Johan', 'Nilsson', 'johan@gmail.com', '2022-01-10', 2),
       (5, 'Lisa', 'Smith', 'lisa@gmail.com', '2023-08-25', 2);


INSERT INTO access_card (card_id, card_number, issue_date, valid_date, employee_id)
VALUES (1, 'CARD-1001', '2020-03-16', '2027-03-15', 1),
       (2, 'CARD-1002', '2019-11-21', '2026-11-20', 3),
       (3, 'CARD-1003', '2022-01-11', '2027-01-10', 4);



SELECT e.first_name, e.last_name, d.name AS department_name
FROM employee e
         INNER JOIN department d ON e.department_id = d.department_id;


SELECT d.name AS department_name, e.first_name, e.last_name
FROM department d
         LEFT JOIN employee e ON e.department_id = d.department_id
ORDER BY d.name;


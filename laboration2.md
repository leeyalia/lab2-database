## 1. Entities
Entities: Employee, Department, AccessCard.
*Why:* the text describes things the system must store facts about.


## 2. Attributes
- **Employee:** first_name, last_name, email (UNIQUE), employment_date
- **Department:** name, office_location
- **AccessCard:** card_number (UNIQUE), issue_date, valid_until
  *Why:* these are the details the text asks us to save.


## 3. Relationships
- Employee → Department: many-to-one, required ("each employee belongs to exactly one department")
- Employee → AccessCard: one-to-zero-or-one ("at most one card, but may have none")


## 4. Keys and rules
- department.department_id: PK
- employee.employee_id: PK, employee.department_id: FK → department, NOT NULL
- access_card.employee_id: FK → employee, UNIQUE (prevents two cards per employee)


## 5. Data model
![Data model](image/data model.png)
The model has three tables. Each employee belongs to exactly one department (many-to-one), and each employee has at 
most one access card (one-to-zero-or-one).


## 6. SQL query results
### G1: Employees with department (INNER JOIN)
![G1 result](image/G1.png)
*Explanation:* this returns 5 rows, one per employee. HR is not in the result, because no employee belongs to it.

### G2: Departments with employees (LEFT JOIN)
![G2 result](image/G2.png)
*Explanation:* the empty department still appears, with NULL in the employee columns.


## 7. Java model
- **`Department`** maps to the `department` table. Its `id`, `name` and `officeLocation` fields correspond to the 
columns.
- **`Employee`** maps to the `employee` table. Its fields correspond to the columns, and `department_id` becomes 
a reference to a `Department` object.
- **`AccessCard`** maps to the `access_card` table. Its fields correspond to the columns, but it has no reference back 
to the employee.

**Relationships in Java:**
- `Employee` holds a `Department` reference (required), which represents the many-to-one relationship.
- `Employee` holds an `AccessCard` reference that may be `null`, which represents the optional one-to-zero-or-one 
relationship.
- `Department` and `AccessCard` have no list or reference back to employees, as the assignment requires.

**Program output:**
![Program output](image/javaPrintout.png)


## 8. How to run the program
1. Open the project in IntelliJ.
2. Run `Main.java` in the `src/main/java` folder.
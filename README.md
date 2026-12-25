# Employee Management System (DAO Pattern)

A Java console application that manages employee records in MySQL using JDBC and the DAO (Data Access Object) design pattern.

## Features

- Insert an employee
- Update an employee
- Delete an employee
- Search an employee by ID
- Show all employees

## Technologies

- Java
- JDBC
- MySQL
- MySQL Connector/J

## Project Structure

| File | Purpose |
|------|---------|
| `Main.java` | Menu and program entry point |
| `Employee.java` | Model class for employee data |
| `EmployeeDAO.java` | Interface that lists the database operations |
| `EmployeeDAOImpl.java` | JDBC code for those operations |
| `DBConnection.java` | Creates the database connection |
| `db.properties` | Database settings (you create this; not uploaded to GitHub) |


## Menu

```
===== EMPLOYEE MANAGEMENT =====
1. Insert employee
2. Update employee
3. Delete employee
4. Search employee by ID
5. Show all employees
6. Exit
```

## What I Learned

- Using the DAO pattern to separate database code from the menu
- Using `PreparedStatement` to prevent SQL injection
- Closing resources automatically with try-with-resources
- Keeping database passwords out of GitHub

## Future Improvements

- Move all user input out of the DAO class
- Validate user input
- Add a service layer
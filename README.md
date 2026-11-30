# Employee Management System (EMS)

A JavaFX desktop application for managing a company's employees and departments.
An administrator logs in, then adds, views, searches, updates and deletes employee records.
Salaries are calculated automatically based on the employee type, and all data is saved to
files so nothing is lost when the application is closed.

---

## Features

- **Login / Logout** – the app starts with a login screen; wrong credentials show an error message.
- **Add Employee** – form with name, age, gender, department and employee type.
  The salary fields change based on the selected type, and the total salary is shown live.
- **View Employees** – all employees are listed in a table, including the calculated salary.
- **Search & Filter** – search by employee ID (with live suggestions) and filter by department.
- **Update Employee** – select an employee from the table, edit their data in a form, and save.
- **Delete Employee** – delete the selected employee after a confirmation dialog.
- **File Storage** – employees and user accounts are saved to JSON files and loaded on startup.

### Employee Types and Salary

| Type | Extra Information | Monthly Salary |
|------|-------------------|----------------|
| Full-Time | Basic salary, Bonus | `Basic Salary + Bonus` |
| Part-Time | Hourly rate, Hours worked | `Hourly Rate × Hours Worked` |

Example: basic salary 15,000 EGP + bonus 2,000 EGP = **17,000 EGP**;
100 EGP/hour × 80 hours = **8,000 EGP**.

### Departments

IT, Human Resources, Finance, Marketing, Sales — selected from a drop-down list.

---

## OOP Principles Used

| Principle | Where |
|-----------|-------|
| **Encapsulation** | All employee fields are `private`/`protected` and accessed through getters and validated setters. |
| **Inheritance** | `FullTimeEmployee` and `PartTimeEmployee` extend the `Employee` class. |
| **Polymorphism** | Each subclass overrides `updateSalary(...)` with its own salary formula. |
| **Abstraction** | `Employee` is an `abstract` class with the abstract method `updateSalary(...)`. |

---

## Requirements

- **Java JDK 17** or newer
- **Apache Maven 3.8** or newer

JavaFX and Jackson are downloaded automatically by Maven — no manual setup needed.

Check your versions:

```bash
java -version
mvn -version
```

---

## How to Compile and Run

### Option 1: Terminal (Maven)

```bash
# 1. Clone the repository
git clone https://github.com/Aslam-Said/Employee-Management-System.git
cd Employee-Management-System

# 2. Compile
mvn clean compile

# 3. Run
mvn javafx:run
```

> **Important:** run the app from the project root folder, because the data files are read
> from the `data/` folder relative to where the app is started.

### Option 2: IntelliJ IDEA

1. **File → Open** and select the project folder (IntelliJ detects `pom.xml` automatically).
2. Wait for Maven to download the dependencies.
3. Run `app.Launcher` (or use the Maven tool window: **Plugins → javafx → javafx:run**).

### Option 3: VS Code

1. Install the **Extension Pack for Java**.
2. Open the project folder.
3. **Terminal → Run Task → Run JavaFX application**.

---

## Login Credentials

User accounts are stored in `data/users.json`. Demo accounts:

| Username | Password |
|----------|----------|
| `yara`   | `yara2010` |
| `ashour` | `ashour123` |
| `kimo`   | `kimo123` |

To add an account, add a new entry to `data/users.json`:

```json
{ "username": "admin", "password": "admin123", "loggedIn": false }
```

---

## Data Storage

| File | Content |
|------|---------|
| `data/employees.json` | All employee records |
| `data/users.json` | Login accounts |

- **Format:** JSON, read and written with the Jackson library.
- **Location:** the `data/` folder in the project root.
- Each employee is saved with an `empClass` field (`FullTime` or `PartTime`), so the correct
  subclass and its salary information are rebuilt when the app starts again.
- The file is updated automatically after every add, update and delete.
- If `employees.json` does not exist, it is created empty on the first run.

Example employee record:

```json
{
  "empClass": "PartTime",
  "id": 1,
  "name": "Omar ashour",
  "age": 22,
  "gender": "Male",
  "type": "PartTime",
  "department": { "departmentName": "HUMAN_RESOURCES", "departmentID": 2 },
  "hourlyRate": 24.0,
  "hoursWorked": 11.0,
  "salary": 264.0
}
```

---

## Input Validation

- Name must not be empty.
- Age must be a whole number greater than 0.
- Salary, bonus, hourly rate and hours worked must be numbers greater than 0.
- Gender, department and employee type must be selected.
- Update and delete require an employee to be selected from the table first.
- Invalid input shows an error message and is never saved.

---

## Project Structure

```
Employee-Management-System/
├── pom.xml                          # Maven build file
├── data/
│   ├── employees.json               # Saved employees
│   └── users.json                   # Login accounts
└── src/main/
    ├── java/
    │   ├── app/                     # Entry point
    │   │   ├── Launcher.java
    │   │   └── MainApp.java
    │   ├── controller/              # GUI controllers (one per screen)
    │   │   ├── LoginController.java
    │   │   ├── HomeController.java
    │   │   ├── addController.java
    │   │   ├── ViewController.java
    │   │   ├── UpdateController.java
    │   │   └── UpdateFormController.java
    │   └── model/
    │       ├── Manager/             # Main business logic (Singleton)
    │       │   └── Manager.java
    │       ├── Core/                # Login, search, view, update, delete logic
    │       ├── Connection/          # File handling (JSON read/write)
    │       └── EmployeeAndDepartment/
    │           ├── Employee.java            # abstract
    │           ├── FullTimeEmployee.java
    │           ├── PartTimeEmployee.java
    │           ├── Department.java
    │           ├── DepartmentName.java      # enum
    │           ├── DepartmentManager.java
    │           └── validationException.java
    └── resources/
        ├── style.css
        └── view/                    # FXML screens
            ├── Login.fxml
            ├── Home.fxml
            ├── Add.fxml
            ├── View.fxml
            ├── Update.fxml
            └── UpdateForm.fxml
```

### Architecture

```
GUI (controller + FXML)  ──►  Manager  ──►  Model classes (Employee, Department, ...)
                                  │
                                  └──►  Connection (JSON files in data/)
```

The GUI only handles user input and display. All business logic lives in `Manager` and
`model.Core`, and all file reading/writing lives in `model.Connection`.

---

## UML Class Diagram

The class diagram is in `docs/EMS_Class_Diagram.drawio`.
Open it at [app.diagrams.net]([https://app.diagrams.net](https://drive.google.com/file/d/1cirqNzxfz74MoOaheonQhHv_keahh1WE/view?usp=sharing)) → **File → Open from → Device**.

---

## Usage Walkthrough

1. Start the app and log in.
2. Click **Add** → fill in the form → choose **Full-Time** or **Part-Time** → enter the salary info → save.
3. Click **View** → the new employee appears in the table with the calculated salary.
4. Type an ID in the search box or choose a department to filter.
5. Click **Update** → select an employee → edit → **Save**.
6. In **View**, select an employee → **Delete** → confirm.
7. Close and reopen the app — all changes are still there.
8. Click **Logout** to return to the login screen.

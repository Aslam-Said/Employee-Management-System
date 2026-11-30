
package model.Manager;
import java.util.ArrayList;
import java.io.IOException;
import model.EmployeeAndDepartment.Employee;
import model.EmployeeAndDepartment.Department;
import model.EmployeeAndDepartment.DepartmentName;
import model.EmployeeAndDepartment.FullTimeEmployee;
import model.EmployeeAndDepartment.PartTimeEmployee;
import model.Connection.ConnectionEmployees;
import model.Core.Account;
import model.Core.Login;

import static model.Core.Update.update;

public class Manager {

    private Login login;
    private Account user;
    private ConnectionEmployees connection;

    private ArrayList<Employee> employees;
    private Department[] dep;

    private static Manager manager;


    private Manager() throws IOException {

        this.connection = new ConnectionEmployees();
        this.employees = connection.read();

        int i = 1;

        this.dep = new Department[5];

        this.dep[0] = new Department(DepartmentName.IT, i++);
        this.dep[1] = new Department(DepartmentName.HUMAN_RESOURCES, i++);
        this.dep[2] = new Department(DepartmentName.FINANCE, i++);
        this.dep[3] = new Department(DepartmentName.MARKETING, i++);
        this.dep[4] = new Department(DepartmentName.SALES, i++);


        // Reconnect employees to their departments
        for (Employee e : employees) {

            if (e.getDepartment() == null)
                continue;

            int departmentID = e.getDepartment().getDepartmentID();

            if (departmentID >= 1 && departmentID <= 5) {

                e.setDepartment(dep[departmentID - 1]);

                dep[departmentID - 1].addEmployee(e);
            }
        }

        this.login = new Login();
        this.user = null;
    }


    // Singleton
    public static Manager getInstance() throws IOException {

        if (manager == null) {
            manager = new Manager();
        }

        return manager;
    }


    private void enterUserPass(String username, String password) {

        user = new Account(username, password);
    }


    private Boolean attemptLogin() {

        if (user == null)
            return false;

        return login.loginUser(user);
    }


    public Boolean loginButtonAction(String username, String password) {

        enterUserPass(username, password);

        attemptLogin();

        if (login.success())
            return true;
        else
            return false;
    }


    public void updateUser(Employee employee, String name,
                           int age, double x, double y) throws IOException {

        if (employee.getType() == Employee.type.FullTime) {

            try {
                update(employee, name, age, x, y);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(e.getMessage());
            }

        } else {

            try {
                update(employee, name, age, x, (int) y);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(e.getMessage());
            }
        }

        connection.write(employees);
    }


    public Boolean addUser(Employee.gender gender,
                           Employee.type type,
                           int Age,
                           DepartmentName department,
                           String Name,
                           double monthly,
                           double bonus) throws IOException {

        Employee employee;

        if (type == Employee.type.FullTime) {

            employee = new FullTimeEmployee(
                    gender, type, Age,
                    dep[department.ordinal()],
                    Name, bonus, monthly
            );

        } else {

            employee = new PartTimeEmployee(
                    gender, Age,
                    dep[department.ordinal()],
                    Name, monthly, bonus
            );
        }

        employees.add(employee);

        dep[department.ordinal()].addEmployee(employee);

        connection.write(employees);

        return true;
    }
    public ArrayList<Employee> getEmployees() {

        return new ArrayList<>(employees);
    }


    // Get all departments
    public ArrayList<Department> getDepartments() {

        ArrayList<Department> result = new ArrayList<>();

        for (Department d : dep) {
            result.add(d);
        }

        return result;
    }

}

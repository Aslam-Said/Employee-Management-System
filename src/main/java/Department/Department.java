
package Department;

import model.EmployeeAndDepartment.Employee;
import java.util.ArrayList;

public class Department {

    private DepartmentName departmentName;
    private final int departmentID;
    private ArrayList<Employee> employees = new ArrayList<>();

    public Department(DepartmentName departmentName, int departmentID) {
        this.departmentName = departmentName;
        this.departmentID = departmentID;
    }

    public DepartmentName getDepartmentName() {
        return departmentName;
    }

    public int getDepartmentID() {
        return departmentID;
    }

    public boolean addEmployee(Employee employee) {
        if (employee == null || employees.contains(employee))
            return false;

        employees.add(employee);
        return true;
    }

    public boolean removeEmployee(Employee employee) {
        return employees.remove(employee);
    }

    public ArrayList<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }
}

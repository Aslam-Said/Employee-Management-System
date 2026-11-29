package model.Manager;

import model.Connection.ConnectionEmployees;
import model.EmployeeAndDepartment.Department;
import model.EmployeeAndDepartment.Employee;

import java.io.IOException;
import java.util.ArrayList;

public class Manager {
    private ConnectionEmployees connection;
    private ArrayList<Employee> employees;
    private Department[] department;

    public Manager() throws IOException {
        this.connection = new ConnectionEmployees();
        this.employees = connection.read();

    }
}

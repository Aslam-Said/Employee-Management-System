package model.Manager;

import model.Connection.ConnectionEmployees;
import model.Core.Login;
import model.Core.searchEmployee;
import model.EmployeeAndDepartment.Department;
import model.EmployeeAndDepartment.DepartmentName;
import model.EmployeeAndDepartment.Employee;
import model.EmployeeAndDepartment.FullTimeEmployee;

import java.io.IOException;
import java.util.ArrayList;

import static model.Core.Update.update;

public class Manager {
    private Login login;
    private Account user;
    private ConnectionEmployees connection;
    private ArrayList<Employee> employees;
    private Department dep1;
    private Department dep2;
    private Department dep3;
    private Department dep4;
    private Department dep5;


    public Manager() throws IOException {
        this.connection = new ConnectionEmployees();
        this.employees = connection.read();
        int i = 1;
        this.dep1 = new Department(DepartmentName.HUMAN_RESOURCES , i++);
        this.dep2 = new Department(DepartmentName.IT, i++);
        this.dep3 = new Department(DepartmentName.FINANCE , i++);
        this.dep4 = new Department(DepartmentName.MARKETING , i++);
        this.dep5 = new Department(DepartmentName.SALES , i++);

        for(Employee e : employees){
            if(e.getDepartment().getDepartmentID() == 1)e.setDepartment(dep1);
            else if(e.getDepartment().getDepartmentID() == 2)e.setDepartment(dep2);
            else if(e.getDepartment().getDepartmentID() == 3)e.setDepartment(dep3);
            else if(e.getDepartment().getDepartmentID() == 4)e.setDepartment(dep4);
            else if(e.getDepartment().getDepartmentID() == 5)e.setDepartment(dep5);
        }

        this.login = new Login();
        this.user = null;

    }

    private void enterUserPass(String username , String password){
        user = new Account(username , password);
    }

    private Boolean attemptLogin(){
        if(user == null)return false;
        Boolean ret = login.loginUser(user);
        if(ret)return true;
        else return false;
    }

    public String loginButtonAction(String username , String password){
        enterUserPass(username , password);
        attemptLogin();
        return login.showMessage();
    }

    public void updateUser(Employee employee , String name , int age , double x , double y){
        if(employee.getType() == Employee.type.FullTime){
            try {
                update(employee,name , age , x , y);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(e.getMessage());
            }

        }
        else{
            try {
                update(employee , name , age , x , (int)y);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(e.getMessage());
            }
        }
    }

    public Boolean addUser(Employee.gender gender, Employee.type type, int Age, DepartmentName department,
                           String Name,double monthly, double bonus){
        try {
            Employee employee;
            if(type== Employee.type.FullTime){
                employee=new FullTimeEmployee(gender,type,Age,)
            }
        }

    }

}

package model.Manager;

import model.Connection.ConnectionEmployees;
import model.Core.Account;
import model.Core.DeleteEmployee;
import model.Core.Login;
import model.Core.searchEmployee;
import model.EmployeeAndDepartment.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

import static model.Core.Update.update;

public class Manager {
    private Login login;
    private Account user;
    private ConnectionEmployees connection;
    private ArrayList<Employee> employees;
    private Department[] dep;
    private static Manager manager;
    private Employee updatingEmployee;

    private Manager() throws IOException {
        this.connection = new ConnectionEmployees();
        this.employees = connection.read();
        if(employees.isEmpty()){
            Employee.setStartCnt(0);
        }
        else if (!employees.isEmpty()) {
            Employee last = employees.get(employees.size() - 1);
            Employee.setStartCnt(last.getId());
        }
        int i = 1;
        this.dep = new Department[5];
        this.dep[0] = new Department(DepartmentName.IT, i++);
        this.dep[1] = new Department(DepartmentName.HUMAN_RESOURCES, i++);
        this.dep[2] = new Department(DepartmentName.FINANCE , i++);
        this.dep[3] = new Department(DepartmentName.MARKETING , i++);
        this.dep[4] = new Department(DepartmentName.SALES , i++);

        for(Employee e : employees){
            if(e.getDepartment().getDepartmentID() == 1){
                e.setDepartment(dep[0]);
            }
            else if(e.getDepartment().getDepartmentID() == 2){
                e.setDepartment(dep[1]);
            }
            else if(e.getDepartment().getDepartmentID() == 3){
                e.setDepartment(dep[2]);
            }
            else if(e.getDepartment().getDepartmentID() == 4){
                e.setDepartment(dep[3]);
            }
            else if(e.getDepartment().getDepartmentID() == 5){
                e.setDepartment(dep[4]);
            }
        }

        this.login = new Login();
        this.user = null;

    }

    public void setUpdatingEmployee(Employee updatingEmployee) {
        this.updatingEmployee = updatingEmployee;
    }

    public Employee getUpdatingEmployee() {
        return updatingEmployee;
    }

    public static Manager getInstance() throws IOException {
        if (manager == null) {
            manager = new Manager();
        }
            return manager;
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

    public Boolean loginButtonAction(String username , String password){
        enterUserPass(username , password);
        attemptLogin();
        if(login.success())return true;
        else return false;
    }

    public Boolean logoutButtonAction(){
        login.logout();
        return !login.success();
    }


    public void updateUser(Employee employee , String name , int age , double x , double y) throws IOException{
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
        updatingEmployee = null;
        connection.write(employees);
    }

    public Boolean addUser(Employee.gender gender, Employee.type type, int Age, DepartmentName department,
                           String Name,double monthly, double bonus) throws IOException {

        Employee employee;
        if (type == Employee.type.FullTime) {
            employee = new FullTimeEmployee(gender, type, Age, dep[department.ordinal()], Name, bonus, monthly);
        } else
            employee = new PartTimeEmployee(gender, Age, dep[department.ordinal()], Name, monthly, bonus);
        employees.add(employee);

        connection.write(employees);

        return true;
    }

    public ArrayList<Employee> getEmployees(){return employees;}

    public boolean deleteUser(int id) throws IOException {
        boolean removed = DeleteEmployee.delete(employees, id);
        if (removed) {
            connection.write(employees);
        }
        return removed;
    }

    public ArrayList<Employee> searchEmployees(String query, String departmentName) {

        ArrayList<Employee> result = searchEmployee.search(employees, query);

        if (departmentName != null && !departmentName.equals("All departments")) {
            Department selectedDep = null;
            for (Department d : dep) {
                if (d.toString().equals(departmentName)) {
                    selectedDep = d;
                    break;
                }
            }
            if (selectedDep != null) {
                result = searchEmployee.search(result, selectedDep);
            }
        }

        return result;
    }
}

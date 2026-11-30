
package model.Core;
import model.Manager.Manager;
import model.EmployeeAndDepartment.*;

import java.io.IOException;

public class AddEmployee {
    private Manager manager;
    public AddEmployee(Manager manager) {
        this.manager = manager;
    }

    public boolean addFullTimeEmployee(
            Employee.gender gender,
            int age,
            DepartmentName department,
            String name,
            double monthlyBonus,
            double monthlySalary
    ) throws IOException {

        return manager.addUser(
                gender,
                Employee.type.FullTime,
                age,
                department,
                name,
                monthlySalary,
                monthlyBonus
        );
    }

    public boolean addPartTimeEmployee(
            Employee.gender gender,
            int age,
            DepartmentName department,
            String name,
            double hourlyRate,
            double hoursWorked
    ) throws IOException {

        return manager.addUser(
                gender,
                Employee.type.PartTime,
                age,
                department,
                name,
                hourlyRate,
                hoursWorked
        );
    }

}

package model.Core;
import model.EmployeeAndDepartment.Employee;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ViewEmployee {

    private ViewEmployee() {
    }

    public static List<Employee> viewAll(List<Employee> employees) {
        if (employees == null)
            return Collections.emptyList();
        return List.copyOf(employees);
    }
}
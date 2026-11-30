package model.Core;

import model.EmployeeAndDepartment.Employee;

import java.util.List;

public class DeleteEmployee {

    private DeleteEmployee() {
    }

    public static boolean delete(List<Employee> employees, int id) {
        if (employees == null)
            return false;
        return employees.removeIf(e -> e.getId() == id);
    }

    public static String confirmationMessage(Employee e) {
        return String.format("Delete employee #%d (%s)?%nThis cannot be undone.",
                e.getId(), e.getName());
    }
}
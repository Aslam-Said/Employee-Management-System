package model.Core;

import model.EmployeeAndDepartment.Employee;

import java.util.List;

public class DeleteEmployee {

    private DeleteEmployee() {
    }

    /**
     * Deletes the employee with the given ID from the list.
     * Returns true if an employee was removed, false if the list is null
     * or no employee has that ID.
     */
    public static boolean delete(List<Employee> employees, int id) {
        if (employees == null)
            return false;
        return employees.removeIf(e -> e.getId() == id);
    }

    /** Text for the confirmation dialog (kept here so the controller has no wording logic). */
    public static String confirmationMessage(Employee e) {
        return String.format("Delete employee #%d (%s)?%nThis cannot be undone.",
                e.getId(), e.getName());
    }
}
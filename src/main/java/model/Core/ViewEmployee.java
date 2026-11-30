package model.Core;

import model.EmployeeAndDepartment.Employee;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;

/**
 * Backend logic for the View page: how employees are shown and filtered.
 * No JavaFX in here, so the model stays independent of the GUI.
 */
public class ViewEmployee {

    public static final String ALL_DEPARTMENTS = "All departments";
    private static final String NA = "-";

    private ViewEmployee() {
    }

    /** Returns a read-only snapshot of all employees. */
    public static List<Employee> viewAll(List<Employee> employees) {
        if (employees == null)
            return Collections.emptyList();
        return List.copyOf(employees);
    }

    // ---------- Display text for each table column ----------

    public static String genderText(Employee e) {
        return e.getGender() == null ? NA : e.getGender().toString();
    }

    public static String departmentText(Employee e) {
        // If your Department class has no toString(), replace the
        // String.valueOf(...) below with its name getter.
        return e.getDepartment() == null ? NA : String.valueOf(e.getDepartment());
    }

    public static String typeText(Employee e) {
        if (e.getType() == null)
            return NA;
        return e.getType() == Employee.type.FullTime ? "Full-Time" : "Part-Time";
    }

    public static String salaryText(Employee e) {
        // Locale.US keeps digits and the decimal point the same on every PC
        return String.format(Locale.US, "%.2f", e.getSalary());
    }

    // ---------- Live search / filter ----------

    /**
     * Does this employee pass the current filters?
     * text: matches ID, name or department (case-insensitive, "contains").
     * departmentName: exact department (case-insensitive); null, empty or
     * ALL_DEPARTMENTS means "any department".
     */
    public static boolean matches(Employee e, String text, String departmentName) {
        if (departmentName != null && !departmentName.isEmpty()
                && !ALL_DEPARTMENTS.equals(departmentName)
                && !departmentText(e).equalsIgnoreCase(departmentName)) {
            return false;
        }

        if (text == null || text.trim().isEmpty())
            return true;

        String query = text.trim().toLowerCase();
        return String.valueOf(e.getId()).contains(query)
                || String.valueOf(e.getName()).toLowerCase().contains(query)
                || departmentText(e).toLowerCase().contains(query);
    }

    /** Items for the department filter: "All departments" first, then each department once. */
    public static List<String> departmentNames(List<Employee> employees) {
        TreeSet<String> names = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        if (employees != null) {
            for (Employee e : employees) {
                names.add(departmentText(e));
            }
        }
        List<String> result = new ArrayList<>();
        result.add(ALL_DEPARTMENTS);
        result.addAll(names);
        return result;
    }
}
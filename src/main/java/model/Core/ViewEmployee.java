package model.Core;

import model.EmployeeAndDepartment.Employee;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;

public class ViewEmployee {

    public static final String ALL_DEPARTMENTS = "All departments";
    private static final String NA = "-";

    private ViewEmployee() {
    }

    public static List<Employee> viewAll(List<Employee> employees) {
        if (employees == null)
            return Collections.emptyList();
        return List.copyOf(employees);
    }

    public static String genderText(Employee e) {
        return e.getGender() == null ? NA : e.getGender().toString();
    }

    public static String departmentText(Employee e) {
        return e.getDepartment() == null ? NA : String.valueOf(e.getDepartment());
    }

    public static String typeText(Employee e) {
        if (e.getType() == null)
            return NA;
        return e.getType() == Employee.type.FullTime ? "Full-Time" : "Part-Time";
    }

    public static String salaryText(Employee e) {
        return String.format(Locale.US, "%.2f", e.getSalary());
    }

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
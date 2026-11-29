
package model.EmployeeAndDepartment;

import java.util.ArrayList;

public class DepartmentManager {

    private ArrayList<Department> departments = new ArrayList<>();
    private static int nextID = 1;
    public boolean addDepartment(Department department) {

        if (department == null)
            return false;

        for (Department d : departments) {

            if (d.getDepartmentID() == department.getDepartmentID()
                    || d.getDepartmentName() == department.getDepartmentName()) {
                return false;
            }
        }

        departments.add(department);
        return true;
    }

    public Department createDepartment(DepartmentName name) {

        if (name == null)
            return null;

        for (Department d : departments) {
            if (d.getDepartmentName() == name)
                return null;
        }

        Department department = new Department(name, nextID);

        if (addDepartment(department)) {
            nextID++;
            return department;
        }

        return null;
    }

    public boolean removeDepartment(int id) {

        for (int i = 0; i < departments.size(); i++) {

            if (departments.get(i).getDepartmentID() == id) {
                departments.remove(i);
                return true;
            }
        }

        return false;
    }

    public Department findDepartmentByID(int id) {

        for (Department d : departments) {
            if (d.getDepartmentID() == id)
                return d;
        }

        return null;
    }

    public ArrayList<Department> getDepartments() {
        return new ArrayList<>(departments);
    }
}

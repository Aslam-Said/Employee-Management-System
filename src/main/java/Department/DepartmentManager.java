package Department;
import java.util.ArrayList;
public class DepartmentManager {

    private ArrayList<Department> departments = new ArrayList<>();

    public boolean addDepartment(Department department) {

        for (Department d : departments) {

            if (d.getDepartmentID() == department.getDepartmentID() || d.getDepartmentName() == department.getDepartmentName()) {
                return false;
            }
        }

        departments.add(department);
        return true;
    }

    public boolean removeDepartment(int id) {

        for (Department d : departments) {

            if (d.getDepartmentID() == id) {
                departments.remove(d);
                return true;
            }
        }

        return false;
    }

    public Department findDepartmentByID(int id) {

        for (Department d : departments) {

            if (d.getDepartmentID() == id) {
                return d;
            }
        }

        return null;
    }

    public ArrayList<Department> getDepartments() {
        return departments;
    }
}

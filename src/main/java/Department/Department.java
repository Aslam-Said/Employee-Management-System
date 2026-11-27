package Department;
import model.Employee;
import java.util.ArrayList;
public class Department {
    private DepartmentName DepartmentName;
    private  final int  DepartmentID;
    private ArrayList<Employee> Employees = new ArrayList<>();
    public Department(DepartmentName DepartmentName, int DepartmentID) {
        this.DepartmentName = DepartmentName;
        this.DepartmentID = DepartmentID;
    }
    public String getDepartmentName() {
        return DepartmentName.toString();
    }
    public int getDepartmentID() {
        return DepartmentID;
    }


}

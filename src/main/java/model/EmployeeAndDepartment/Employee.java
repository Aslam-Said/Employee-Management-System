package model.EmployeeAndDepartment;

import java.util.HashMap;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.util.HashMap;
import java.util.Map;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "empClass"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = FullTimeEmployee.class, name = "FullTime"),
        @JsonSubTypes.Type(value = PartTimeEmployee.class, name = "PartTime")
})

public abstract class Employee {

    public enum gender {
        Male,
        Female
    }

    public enum type {
        FullTime,
        PartTime
    }

    static  int cnt=0;

    private int Id;

    private String Name;

    private Department department;

    private int Age;

    private type Type;

    protected double Salary;

    private gender Gender;

    protected Map<String,String>errors=new HashMap<>();

    private int startCnt;

    public Employee(){};

    public Employee( gender gender, type Type,
                    int age, Department department, String name) {
        if(gender==null)
            errors.put("Gender","Gender section is not selected");
        else
            this.Gender = gender;

        if(Type==null)
            errors.put("Type","Type section is not selected");
        else
            this.Type = Type;

        if(age<=0) {
            errors.put("Age","Invaild Age: it must be greater than zero");
        }
        else
            this.Age=age;

        if(department==null)

            errors.put("Department","Department section must be selected");
        else

            this.department = department;

        if(name.isBlank())
            errors.put("Name","You must filled this section");
        else

            Name = name;

        cnt++;

        Id = cnt;

    }

    public static void setStartCnt(int startCnt) {
        cnt = startCnt;
    }

    public int getId() {
        return Id;
    }

    public gender getGender() {
        return Gender;
    }

    public double getSalary() {
        return Salary;
    }

    public type getType() {
        return Type;
    }

    public int getAge() {
        return Age;
    }

    public Department getDepartment() {
        return department;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public Boolean setDepartment(Department department) {
        if(department==null){
            return false;
        }
        this.department = department;
        return true;
    }

    public Boolean setAge(int age) {
        if(age<=0){
            return false;
        }
        Age = age;
        return true;
    }

    public void setType(type Type) {
        this.Type = Type;
    }

    public Boolean setSalary(double salary) {
        if (salary <= 0) {
            return false;
        }
        this.Salary = salary;
        return true;
    }

    public void setGender(Employee.gender gender) {
        this.Gender = gender;
    }

    public void setId(int id) {
        this.Id = id;
    }

    public abstract Boolean updateSalary(double x,double y);



}

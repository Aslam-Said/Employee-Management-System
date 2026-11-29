package model.EmployeeAndDepartment;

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

    private double Salary;

    private gender Gender;

    public Employee(double salary, gender gender, type Type,
                    int age, Department department, String name) {
        if(salary<=0){
            throw new IllegalArgumentException("Invaild Salary");
        }
        else
            this.Salary=salary;

        this.Gender = gender;

        this.Type = Type;

        if(age<=0) {
            throw new IllegalArgumentException("Invaild Age");
        }
        else
            this.Age=age;

        if(department==null)
            throw new IllegalArgumentException("Invaild model.Department");
        else
            this.department = department;

        Name = name;

        cnt++;

        Id = cnt;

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
        if(salary<=0){
            return false;
        }
        Salary = salary;
        return true;
    }

    public abstract Boolean updateSalary(double x,double y);


}

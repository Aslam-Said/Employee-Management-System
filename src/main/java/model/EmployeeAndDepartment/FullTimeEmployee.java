package model.EmployeeAndDepartment;
import model.EmployeeAndDepartment.Department;
public class FullTimeEmployee extends Employee{
    private double MonthlySalary;
    private double MonthlyBonus;

    public FullTimeEmployee() {};
    public FullTimeEmployee( gender Gender, type Type, int age, Department department,
                            String name, double monthlyBonus, double monthlySalary) {
        super(Gender, Type, age, department, name);
        if(monthlySalary<=0)
            errors.put("MonthlySalary","Invalid Monthly salary: it must be greater than zero");
        else
            MonthlySalary = monthlySalary;
        if(monthlyBonus<=0)
            errors.put("MonthlyBonus","Invalid Monthly Bonus :it must be greater than zero");
        else
            MonthlyBonus = monthlyBonus;

        this.Salary=calculateSalary(monthlySalary,monthlyBonus);

        if (!errors.isEmpty()){
            throw new validationException(errors);
        }
    }

    public double getMonthlySalary() {
        return MonthlySalary;
    }

    public double getMonthlyBonus() {
        return MonthlyBonus;
    }

    public Boolean setMonthlySalary(int monthlySalary) {
        if(monthlySalary<=0)
            return false;

        MonthlySalary = monthlySalary;
        return true;
    }

    public Boolean setMonthlyBonus(int monthlyBonus) {
        if(monthlyBonus<=0)
            return false;
        MonthlyBonus = monthlyBonus;
        return true;
    }

    public static double calculateSalary(double monthlySalary,double monthlyBonus){
        if(monthlyBonus<=0||monthlySalary<=0)
            return -1;

        return monthlyBonus+monthlySalary;
    }
    public Boolean updateSalary(double monthlySalary,double monthlyBonus){
        if(calculateSalary(monthlySalary,monthlyBonus)==-1)
            return false;
        this.Salary=calculateSalary(monthlySalary,monthlyBonus);
        this.MonthlyBonus=monthlyBonus;
        this.MonthlySalary=monthlySalary;
        return true;
    }
}
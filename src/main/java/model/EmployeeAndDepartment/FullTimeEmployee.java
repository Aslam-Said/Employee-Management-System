package model.EmployeeAndDepartment;
import model.EmployeeAndDepartment.Department;
public class FullTimeEmployee extends Employee{
    private double MonthlySalary;
    private double MonthlyBonus;

    public FullTimeEmployee(double salary, gender Gender, type Type, int age, Department department,
                            String name, int monthlyBonus, int monthlySalary) {
        super(salary, Gender, Type, age, department, name);
        if(MonthlySalary<=0)
            errors.put("Monthly Salary","Invalid Monthly salary: it must be greater than zero");
        else
            MonthlySalary = monthlySalary;
        if(MonthlyBonus<=0)
            errors.put("Monthly Bonus","Invalid Monthly Bonus :it must be greater than zero");
        else
            MonthlyBonus = monthlyBonus;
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

    public Boolean updateSalary(double monthlySalary,double monthlyBonus){
        this.setSalary(this.MonthlySalary+this.MonthlyBonus);
        return true;
    }
}

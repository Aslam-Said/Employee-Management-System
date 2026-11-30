package model.EmployeeAndDepartment;
import java.util.HashMap;
import java.util.Map;
public class PartTimeEmployee extends Employee {

    private double hourlyRate;
    private double hoursWorked;

    public PartTimeEmployee() {};

    public PartTimeEmployee(gender Gender, int age, Department department, String name, double hourlyRate, double hoursWorked) {
        super( Gender, type.PartTime, age, department, name);

        if(hourlyRate<=0)
            errors.put("HourlyRate","Invalid HourRate");
        else
            this.hourlyRate = hourlyRate;

        if(hoursWorked<=0)
            errors.put("HoursWorked","Invalid HourWorked");
        else
            this.hoursWorked = hoursWorked;
        if (!errors.isEmpty()) {
            throw new validationException(errors);
        }
        this.Salary=computeSalary(hourlyRate,hoursWorked);
    }

    public static double computeSalary(double hourlyRate, double hoursWorked) {
        Map<String, String> errors = new HashMap<>();
        if (hourlyRate <= 0)
            errors.put("Hourly Rate", "Invalid Hourly Rate: it must be greater than zero");
        if (hoursWorked <= 0)
            errors.put("Hours Worked", "Invalid Hours Worked: it must be greater than zero");
        if (!errors.isEmpty())
            throw new validationException(errors);
        return hourlyRate * hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    public Boolean setHourlyRate(double hourlyRate) {
        if (hourlyRate <= 0)
            return false;
        this.hourlyRate = hourlyRate;
        return updateSalary(this.hourlyRate , this.hoursWorked);
    }

    public Boolean setHoursWorked(double hoursWorked) {
        if (hoursWorked <= 0)
            return false;
        this.hoursWorked = hoursWorked;
        return updateSalary(this.hourlyRate , this.hoursWorked);
    }

    public Boolean updateSalary(double hourlyRate, double hoursWorked) {
        if (hourlyRate <= 0 || hoursWorked <= 0)
            return false;
        this.Salary=computeSalary(hourlyRate,hoursWorked);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
        return true;
    }
}

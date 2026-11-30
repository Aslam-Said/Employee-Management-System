package controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import model.EmployeeAndDepartment.Department;
import model.EmployeeAndDepartment.Employee;
import model.EmployeeAndDepartment.FullTimeEmployee;
import model.EmployeeAndDepartment.PartTimeEmployee;
import model.Manager.Manager;

import java.io.IOException;
import java.util.Locale;

public class UpdateFormController {

    @FXML private TextField FullNameField;
    @FXML private Label NameErrorLabel;

    @FXML private TextField ageField;
    @FXML private Label AgeErrorLabel;

    @FXML private ComboBox<String> GenderCombo;
    @FXML private ComboBox<String> DepartmentCombo;
    @FXML private ComboBox<String> TypeCombo;

    @FXML private HBox fullTimeBox;
    @FXML private TextField salaryField;
    @FXML private TextField bonusField;

    @FXML private HBox partTimeBox;
    @FXML private TextField hoursField;
    @FXML private TextField rateField;

    @FXML private TextField totalSalaryField;

    @FXML private Button saveButton;

    private Employee employee;
    private HomeController h;


    @FXML
    private void initialize() throws IOException {
        this.employee = Manager.getInstance().getUpdatingEmployee();
        setupCombos();
        if (employee != null) {
            FullNameField.setText(employee.getName());
            ageField.setText(String.valueOf(employee.getAge()));
        }

        if (employee instanceof FullTimeEmployee) {
            FullTimeEmployee ft = (FullTimeEmployee) employee;

            fullTimeBox.setVisible(true);
            fullTimeBox.setManaged(true);
            partTimeBox.setVisible(false);
            partTimeBox.setManaged(false);

            salaryField.setText(String.valueOf(ft.getMonthlySalary()));
            bonusField.setText(String.valueOf(ft.getMonthlyBonus()));

        } else if (employee instanceof PartTimeEmployee) {
            PartTimeEmployee pt = (PartTimeEmployee) employee;

            partTimeBox.setVisible(true);
            partTimeBox.setManaged(true);
            fullTimeBox.setVisible(false);
            fullTimeBox.setManaged(false);

            hoursField.setText(String.valueOf(pt.getHourlyRate()));
            rateField.setText(String.valueOf(pt.getHoursWorked()));
        }
        updateTotal();

        salaryField.textProperty().addListener((obs, oldVal, newVal) -> updateTotal());
        bonusField.textProperty().addListener((obs, oldVal, newVal) -> updateTotal());
        hoursField.textProperty().addListener((obs, oldVal, newVal) -> updateTotal());
        rateField.textProperty().addListener((obs, oldVal, newVal) -> updateTotal());
    }

    private void updateTotal() {
        try {
            double total;

            if (employee instanceof FullTimeEmployee) {
                double salary = Double.parseDouble(salaryField.getText().trim());
                double bonus = Double.parseDouble(bonusField.getText().trim());
                total = salary + bonus;
            } else if (employee instanceof PartTimeEmployee) {
                double hours = Double.parseDouble(hoursField.getText().trim());
                double rate = Double.parseDouble(rateField.getText().trim());
                total = hours * rate;
            } else {
                totalSalaryField.setText("");
                return;
            }

            totalSalaryField.setText(String.format("%.2f", total));

        } catch (NumberFormatException e) {
            totalSalaryField.setText("");
        }
    }

    private void setupCombos() {
        if (employee == null) return;

        String gender = String.valueOf(employee.getGender());
        String department = formatDepartment(employee.getDepartment());
        String type = formatType(employee.getType());

        GenderCombo.getItems().setAll(gender);
        DepartmentCombo.getItems().setAll(department);
        TypeCombo.getItems().setAll(type);

        GenderCombo.setValue(gender);
        DepartmentCombo.setValue(department);
        TypeCombo.setValue(type);
    }

    public void setH(HomeController h) {
        this.h = h;
    }

    private String formatDepartment(Department department) {
        if(department == null)return "";
        if(department.getDepartmentID() == 1)return "IT";
        if(department.getDepartmentID() == 2)return "Human Resource";
        if(department.getDepartmentID() == 3)return "Finance";
        if(department.getDepartmentID() == 4)return "Marketing";
        if(department.getDepartmentID() == 5)return "Sales";
        return "";
    }

    private String formatType(Employee.type t) {
        if (t == null) return "";
        if(t.ordinal() == 0)return "Full Time";
        if(t.ordinal() == 1)return "Part Time";
        return "";
    }


    @FXML
    private void onSaveClicked() throws IOException {
        if (employee == null) return;

        NameErrorLabel.setVisible(false);
        AgeErrorLabel.setVisible(false);

        String name = FullNameField.getText().trim();

        int age;
        try {
            age = Integer.parseInt(ageField.getText().trim());
        } catch (NumberFormatException e) {
            AgeErrorLabel.setText("Invalid Age");
            AgeErrorLabel.setVisible(true);
            return;
        }

        double x;
        double y;
        try {
            if (employee instanceof FullTimeEmployee) {
                x = Double.parseDouble(salaryField.getText().trim());   // salary
                y = Double.parseDouble(bonusField.getText().trim());    // bonus
            } else {
                x = Double.parseDouble(rateField.getText().trim());     // rate
                y = Double.parseDouble(hoursField.getText().trim());    // hours
            }
        } catch (NumberFormatException e) {
            new Alert(Alert.AlertType.ERROR, "Please enter valid numbers").showAndWait();
            return;
        }

        try {
            Manager.getInstance().updateUser(employee, name, age, x, y);
        } catch (IllegalArgumentException e) {
            String msg = e.getMessage();
            if (msg != null && msg.toLowerCase().contains("age")) {
                AgeErrorLabel.setText(msg);
                AgeErrorLabel.setVisible(true);
            } else {
                NameErrorLabel.setText(msg);
                NameErrorLabel.setVisible(true);
            }
            return;
        }

        h.showUpdate();
    }
}

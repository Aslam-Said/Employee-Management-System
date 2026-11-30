package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.control.TextField;

import javafx.scene.control.Label;
import model.EmployeeAndDepartment.*;
import model.Manager.Manager;


import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class addController {
    @FXML private TextField FullNameField;
    @FXML private TextField ageField;
    @FXML private ComboBox<Employee.type> TypeCombo;
    @FXML private ComboBox<Employee.gender> GenderCombo;
    @FXML private ComboBox<DepartmentName> DepartmentCombo;
    @FXML private Label NameErrorLabel;
    @FXML private Label AgeErrorLabel;
    @FXML private VBox dynamicFieldsBox;
    @FXML private Button addButton;
    @FXML private Label GenderErrorLabel;
    @FXML private Label DepartmentErrorLabel;
    @FXML private Label TypeErrorLabel;


    private Label MonthlyRateErrorlabel;
    private Label MonthlyHourErrorlabel;
    private Label BonusErrorLabel;
    private Label MonthlyErrorlabel;
    private TextField MonthlySalaryField;
    private TextField BonusSalaryField;
    private Label TotalSalaryLabel;
    private TextField HourlyPaymentRate;
    private TextField NumberOfHours;
    private  Map<String, Label> errorLabel = new HashMap<>();
    private Manager manger;


    public void initialize(){
        GenderCombo.getItems().setAll(Employee.gender.Male, Employee.gender.Female);
        TypeCombo.getItems().setAll(Employee.type.FullTime, Employee.type.PartTime);
        DepartmentCombo.getItems().setAll(DepartmentName.IT,DepartmentName.FINANCE,DepartmentName.SALES,
                                DepartmentName.HUMAN_RESOURCES,DepartmentName.MARKETING);
        TypeCombo.valueProperty().addListener((obs, oldType, newType) -> renderDynamicField(newType));

        errorLabel.put("Name", NameErrorLabel);
        errorLabel.put("Age", AgeErrorLabel);
        errorLabel.put("Gender", GenderErrorLabel);
        errorLabel.put("Department", DepartmentErrorLabel);
        errorLabel.put("Type", TypeErrorLabel);

    }

    public void setManger(Manager manger){
        this.manger=manger;
    }

    private Label createError(String s){
        Label err = new Label();
        err.setText(s);
        err.getStyleClass().add("error-label");
        err.setWrapText(true);
        err.setVisible(false);
        err.setManaged(false);
        return err;
    }

    private void updatePartTimeSalary() {
        try {
            double hours = Double.parseDouble(NumberOfHours.getText().trim());
            double rate = Double.parseDouble(HourlyPaymentRate.getText().trim());

            double total = PartTimeEmployee.computeSalary(hours,rate);

            if (total != -1) {
                TotalSalaryLabel.setText("Total Salary: " + total);
                TotalSalaryLabel.setVisible(true);
                TotalSalaryLabel.setManaged(true);
            } else {
                TotalSalaryLabel.setVisible(false);
                TotalSalaryLabel.setManaged(false);
            }
        } catch (NumberFormatException e) {
            TotalSalaryLabel.setVisible(false);
            TotalSalaryLabel.setManaged(false);
        }
    }


    private void updateTotalSalary(){

        try {
            double monthly = Double.parseDouble(MonthlySalaryField.getText().trim());
            double bonus = Double.parseDouble(BonusSalaryField.getText().trim());

            double total = FullTimeEmployee.calculateSalary(monthly, bonus);

            if (total != -1) {
                TotalSalaryLabel.setText("Total Salary: " + total);
                TotalSalaryLabel.setVisible(true);
                TotalSalaryLabel.setManaged(true);
            } else {
                TotalSalaryLabel.setVisible(false);
                TotalSalaryLabel.setManaged(false);
            }
        } catch (NumberFormatException e) {
            TotalSalaryLabel.setVisible(false);
            TotalSalaryLabel.setManaged(false);
        }

    }

    private void renderDynamicField(Employee.type type ){
        dynamicFieldsBox.getChildren().clear();
        errorLabel.remove("MonthlySalary");
        errorLabel.remove("MonthlyBonus");
        errorLabel.remove("MonthlyHour");
        errorLabel.remove("MonthlyRate");

        MonthlySalaryField = null;
        BonusSalaryField = null;
        TotalSalaryLabel = null;
        NumberOfHours = null;
        HourlyPaymentRate = null;

        if(Employee.type.FullTime.equals(type)){
            MonthlySalaryField=new TextField();
            BonusSalaryField=new TextField();

            MonthlySalaryField.setPromptText("Enter Monthly Salary");
            MonthlyErrorlabel=createError("Invalid Monthly Salary");
            BonusSalaryField.setPromptText("Enter Bonus Salary");
            BonusErrorLabel=createError("Invalid Bonus Salary");

            errorLabel.put("MonthlySalary", MonthlyErrorlabel);
            errorLabel.put("MonthlyBonus", BonusErrorLabel);

            VBox monthlyCol = new VBox(3, new Label("Monthly Salary"), MonthlySalaryField, MonthlyErrorlabel);
            VBox bonusCol   = new VBox(3, new Label("Bonus Salary"), BonusSalaryField, BonusErrorLabel);

            HBox.setHgrow(monthlyCol, Priority.ALWAYS);
            HBox.setHgrow(bonusCol, Priority.ALWAYS);
            HBox row = new HBox(15, monthlyCol, bonusCol);

            TotalSalaryLabel = new Label();
            TotalSalaryLabel.setVisible(false);
            TotalSalaryLabel.setManaged(false);

            MonthlySalaryField.textProperty().addListener((obs, o, n) -> updateTotalSalary());
            BonusSalaryField.textProperty().addListener((obs, o, n) -> updateTotalSalary());

            dynamicFieldsBox.getChildren().addAll(row, TotalSalaryLabel);
        }
        else if (Employee.type.PartTime.equals(type)) {
            NumberOfHours = new TextField();
            HourlyPaymentRate = new TextField();

            NumberOfHours.setPromptText("Enter Number Of Hours");
            MonthlyHourErrorlabel = createError("Invalid Number Of Hours");
            HourlyPaymentRate.setPromptText("Enter Hourly Rate");
            MonthlyRateErrorlabel = createError("Invalid Hourly Rate");

            errorLabel.put("MonthlyHour", MonthlyHourErrorlabel);
            errorLabel.put("MonthlyRate", MonthlyRateErrorlabel);

            VBox hoursCol = new VBox(3, new Label("Number Of Hours"), NumberOfHours, MonthlyHourErrorlabel);
            VBox rateCol  = new VBox(3, new Label("Hourly Rate"), HourlyPaymentRate, MonthlyRateErrorlabel);

            HBox.setHgrow(hoursCol, Priority.ALWAYS);
            HBox.setHgrow(rateCol, Priority.ALWAYS);

            TotalSalaryLabel = new Label();
            TotalSalaryLabel.setVisible(false);
            TotalSalaryLabel.setManaged(false);

            NumberOfHours.textProperty().addListener((obs, o, n) -> updatePartTimeSalary());
            HourlyPaymentRate.textProperty().addListener((obs, o, n) -> updatePartTimeSalary());

            dynamicFieldsBox.getChildren().addAll(new HBox(15, hoursCol, rateCol), TotalSalaryLabel);
        }

    }

    private void clearError(){

        for(Label error:errorLabel.values()){
            if(error!=null){
            error.setVisible(false);
            error.setManaged(false);
            }
        }

    }

    private void clearForm() {
        FullNameField.clear();
        ageField.clear();
        GenderCombo.setValue(null);
        DepartmentCombo.setValue(null);
        TypeCombo.setValue(null);   // دي بتفضّي الـ dynamic fields لوحدها
        clearError();
    }

    public void holdAdd() throws IOException {

            clearError();
            String Name=FullNameField.getText();
            Boolean parseError=false;
            int Age = 0;
            if(Name.isBlank()){
                NameErrorLabel.setVisible(true);
                NameErrorLabel.setManaged(true);
                parseError=true;
            }
            try {
                Age = Integer.parseInt(ageField.getText().trim());
            } catch (NumberFormatException e) {
                AgeErrorLabel.setVisible(true);
                AgeErrorLabel.setManaged(true);
                parseError = true;
            }

            Employee.gender gender =GenderCombo.getValue();


            Employee.type type=TypeCombo.getValue();

            DepartmentName department=DepartmentCombo.getValue();

            double monthly=0,bonus=0,hours=0,rate=0;

        if (Employee.type.FullTime.equals(type)) {
            try {
                monthly = Double.parseDouble(MonthlySalaryField.getText().trim());
            } catch (NumberFormatException e) {
                MonthlyErrorlabel.setVisible(true);
                MonthlyErrorlabel.setManaged(true);
                parseError = true;
            }

            try {
                bonus = Double.parseDouble(BonusSalaryField.getText().trim());
            } catch (NumberFormatException e) {
                BonusErrorLabel.setVisible(true);
                BonusErrorLabel.setManaged(true);
                parseError = true;
            }
            }

        else if (Employee.type.PartTime.equals(type)) {
            try {
                hours = Double.parseDouble(NumberOfHours.getText().trim());
            } catch (NumberFormatException e) {
                MonthlyHourErrorlabel.setVisible(true);
                MonthlyHourErrorlabel.setManaged(true);
                parseError = true;
            }

            try {
                rate = Double.parseDouble(HourlyPaymentRate.getText().trim());
            } catch (NumberFormatException e) {
                MonthlyRateErrorlabel.setVisible(true);
                MonthlyRateErrorlabel.setManaged(true);
                parseError = true;
            }
        }

            if (parseError) {
                return;
            }

            try {
                if (Employee.type.FullTime.equals(type)) {
                    manger.addUser(gender, type, Age, department, Name, monthly, bonus);
                } else {
                    manger.addUser(gender, type, Age, department, Name, hours, rate);
                }
                clearForm();

            }
            catch (validationException e ) {

                Map<String,String>errors=e.getErrors();
                for(String error:errors.keySet()){
                    Label s=errorLabel.get(error);
                    if(s!=null){
                        s.setText(errors.get(error));
                        s.setVisible(true);
                        s.setManaged(true);
                    }
                }

            }

    }

    

}

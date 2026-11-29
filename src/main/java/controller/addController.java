package controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.control.TextField;

import javafx.scene.control.Label;
import model.EmployeeAndDepartment.*;

import java.awt.*;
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

    private TextField MonthlySalaryField;
    private TextField BonusSalaryField;
    private Label TotalSalaryLabel;
    private TextField HourlyPaymentRate;
    private TextField NumberOfHours;
    private  Map<String, Label> errorLabel = new HashMap<>();



    public void initialize(){
        GenderCombo.getItems().setAll(Employee.gender.Male, Employee.gender.Female);
        TypeCombo.getItems().setAll(Employee.type.FullTime, Employee.type.PartTime);
        DepartmentCombo.getItems().setAll(DepartmentName.IT,DepartmentName.FINANCE,DepartmentName.SALES,
                                DepartmentName.HUMAN_RESOURCES,DepartmentName.MARKETING);
        TypeCombo.valueProperty().addListener((obs, oldType, newType) -> renderDynamicField(newType));
    }

    private Label createError(String s){
        Label err = new Label();
        err.setTextFill(Color.CRIMSON);
        err.setText(s);
        err.setWrapText(true);
        err.setVisible(false);
        err.setManaged(false);
        return err;
    }

    private void updateTotalSalary(){
        Double monthly=Double.parseDouble(MonthlySalaryField.getText().trim());

        Double bonus=Double.parseDouble(BonusSalaryField.getText().trim());

        Double total=FullTimeEmployee.calculateSalary(monthly,bonus);

        if(total!=-1){
            TotalSalaryLabel.setText("Total Salary: "+total);
            TotalSalaryLabel.setVisible(true);
            TotalSalaryLabel.setManaged(true);
        }
        else{

            TotalSalaryLabel.setVisible(false);
            TotalSalaryLabel.setManaged(false);

        }

    }

    private void renderDynamicField(Employee.type type ){
        dynamicFieldsBox.getChildren().clear();
        errorLabel.remove("monthlySalary");
        errorLabel.remove("bonusSalary");
        errorLabel.remove("hoursWorked");
        errorLabel.remove("hourlyRate");

        MonthlySalaryField = null;
        BonusSalaryField = null;
        TotalSalaryLabel = null;

        if(Employee.type.FullTime.equals(type)){
            MonthlySalaryField=new TextField();
            BonusSalaryField=new TextField();

            MonthlySalaryField.setPromptText("Enter Monthly Salary");
            Label MonthlyErrorlabel=createError("Invalid Monthly Salary");
            BonusSalaryField.setPromptText("Enter Bonus Salary");
            Label BonusErrorLabel=createError("Invalid Bonus Salary");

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
        else{               // if it's a partime employee


        }

    }
    public void holdAdd(){

            String Name=FullNameField.getText();

            int Age=Integer.parseInt(ageField.getText());

            Employee.gender gender =GenderCombo.getValue();


            Employee.type type=TypeCombo.getValue();

            DepartmentName department=DepartmentCombo.getValue();

            double monthly=Double.parseDouble(MonthlySalaryField.getText());

            double bouns=Double.parseDouble(BonusSalaryField.getText());

            try {
                new manger.add(gender,type,Age,department,Name,monthly,bouns);
            }
            catch (validationException e) {


            }
    }

    

}

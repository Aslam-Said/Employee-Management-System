package controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import model.EmployeeAndDepartment.Department;
import model.EmployeeAndDepartment.Employee;
import model.Manager.Manager;

import java.io.IOException;
import java.util.List;

public class UpdateController {

    private HomeController h;
    @FXML
    private TableView<Employee> employeeTable;

    @FXML
    private TableColumn<Employee, String> nameCol;

    @FXML
    private TableColumn<Employee, String> ageCol;

    @FXML
    private TableColumn<Employee, String> genderCol;

    @FXML
    private TableColumn<Employee, String> departmentCol;

    @FXML
    private TableColumn<Employee, String> typeCol;

    @FXML
    private Button updateButton;

    @FXML
    private Label errorLabel;

    @FXML
    private void initialize() throws IOException {
        nameCol.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getName()));

        ageCol.setCellValueFactory(cell ->
                new SimpleStringProperty(String.valueOf(cell.getValue().getAge())));

        genderCol.setCellValueFactory(cell ->
                new SimpleStringProperty(String.valueOf(cell.getValue().getGender())));

        departmentCol.setCellValueFactory(cell ->
                new SimpleStringProperty(formatDepartment(cell.getValue().getDepartment())));

        typeCol.setCellValueFactory(cell ->
                new SimpleStringProperty(formatType(cell.getValue().getType())));


        employeeTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                errorLabel.setVisible(false);
            }
        });

        List<Employee> employees = Manager.getInstance().getEmployees();
        ObservableList<Employee> items = FXCollections.observableArrayList(employees);
        employeeTable.setItems(items);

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
    private void onUpdateClicked() throws IOException {
        Employee selected = employeeTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            errorLabel.setVisible(true);
            return;
        }

        errorLabel.setVisible(false);
        Manager.getInstance().setUpdatingEmployee(selected);
        UpdateFormController c = h.loadPage("/view/UpdateForm.fxml");
        c.setH(h);
    }
}
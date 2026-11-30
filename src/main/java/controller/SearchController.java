package controller;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.cell.PropertyValueFactory;

import model.Manager.Manager;
import model.EmployeeAndDepartment.*;
import model.Core.searchEmployee;

import java.util.ArrayList;
import java.io.IOException;

public class SearchController {

    private Manager manager;

    @FXML private TextField idSearchField;
    @FXML private TextField nameSearchField;

    @FXML private ComboBox<String> departmentComboBox;

    @FXML private TableView<Employee> resultsTableView;

    @FXML private TableColumn<Employee, Integer> idColumn;
    @FXML private TableColumn<Employee, String> fullNameColumn;
    @FXML private TableColumn<Employee, Integer> ageColumn;
    @FXML private TableColumn<Employee, String> departmentColumn;
    @FXML private TableColumn<Employee, String> employeeTypeColumn;
    @FXML private TableColumn<Employee, Double> salaryColumn;


    @FXML
    public void initialize() {

        try {
            manager = Manager.getInstance();
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        idColumn.setCellValueFactory(
                new PropertyValueFactory<>("id"));

        fullNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("name"));

        ageColumn.setCellValueFactory(
                new PropertyValueFactory<>("age"));

        departmentColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getDepartment()
                                .getDepartmentName().toString()));

        employeeTypeColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getType().toString()));

        salaryColumn.setCellValueFactory(
                new PropertyValueFactory<>("salary"));

        for (Department dep : manager.getDepartments()) {

            departmentComboBox.getItems().add(
                    dep.getDepartmentName().toString());
        }

        showAllEmployees();
    }


    @FXML
    public void handleSearchById() {

        String query = idSearchField.getText();

        ArrayList<Employee> result =
                searchEmployee.search(manager.getEmployees(), query);

        resultsTableView.setItems(
                FXCollections.observableArrayList(result));
    }


    @FXML
    public void handleSearchByName() {

        String query = nameSearchField.getText();

        ArrayList<Employee> result = new ArrayList<>();

        if (query == null || query.trim().isEmpty()) {
            showAllEmployees();
            return;
        }

        for (Employee emp : manager.getEmployees()) {

            if (emp.getName().toLowerCase()
                    .contains(query.trim().toLowerCase())) {

                result.add(emp);
            }
        }

        resultsTableView.setItems(
                FXCollections.observableArrayList(result));
    }


    @FXML
    public void handleSearchByDep() {

        String selected = departmentComboBox.getValue();

        if (selected == null)
            return;

        Department department = null;

        for (Department dep : manager.getDepartments()) {

            if (dep.getDepartmentName().toString().equals(selected)) {
                department = dep;
                break;
            }
        }

        if (department != null) {

            ArrayList<Employee> result =
                    searchEmployee.search(manager.getEmployees(), department);

            resultsTableView.setItems(
                    FXCollections.observableArrayList(result));
        }
    }


    public void showAllEmployees() {

        resultsTableView.setItems(
                FXCollections.observableArrayList(manager.getEmployees()));
    }
}

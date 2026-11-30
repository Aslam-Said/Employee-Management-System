package controller;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.geometry.Side;
import javafx.scene.control.*;
import model.Core.DeleteEmployee;
import model.Core.ViewEmployee;
import model.EmployeeAndDepartment.Employee;
import model.Manager.Manager;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ViewController {

    @FXML
    private TextField searchField;

    @FXML
    private ComboBox<String> departmentFilter;

    @FXML
    private TableView<Employee> employeeTable;

    @FXML
    private TableColumn<Employee, Number> idColumn;

    @FXML
    private TableColumn<Employee, String> nameColumn;

    @FXML
    private TableColumn<Employee, Number> ageColumn;

    @FXML
    private TableColumn<Employee, String> genderColumn;

    @FXML
    private TableColumn<Employee, String> departmentColumn;

    @FXML
    private TableColumn<Employee, String> typeColumn;

    @FXML
    private TableColumn<Employee, String> salaryColumn;

    @FXML
    private Button deleteButton;

    // TODO: Point this to your shared model employee list (e.g., File.getEmployees() or Connection.employees)
    private List<Employee> backingList = new ArrayList<>();

    private ObservableList<Employee> masterData;
    private FilteredList<Employee> filteredData;

    private Manager manager;


    @FXML
    public void initialize() {
        // 1. Bind columns to Employee getters & ViewEmployee formatters
        idColumn.setCellValueFactory(cell -> new SimpleIntegerProperty(cell.getValue().getId()));
        nameColumn.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getName()));
        ageColumn.setCellValueFactory(cell -> new SimpleIntegerProperty(cell.getValue().getAge()));
        genderColumn.setCellValueFactory(cell -> new SimpleStringProperty(ViewEmployee.genderText(cell.getValue())));
        departmentColumn.setCellValueFactory(cell -> new SimpleStringProperty(ViewEmployee.departmentText(cell.getValue())));
        typeColumn.setCellValueFactory(cell -> new SimpleStringProperty(ViewEmployee.typeText(cell.getValue())));
        salaryColumn.setCellValueFactory(cell -> new SimpleStringProperty(ViewEmployee.salaryText(cell.getValue())));

        // 2. Empty-table placeholder message
        employeeTable.setPlaceholder(new Label("No matching employees found."));

        // 3. Load employees from the shared model list
        masterData = FXCollections.observableArrayList(ViewEmployee.viewAll(backingList));
        filteredData = new FilteredList<>(masterData, e -> true);
        employeeTable.setItems(filteredData);

        // 4. Populate department ComboBox
        refreshDepartmentFilter();

        searchField.textProperty().addListener((obs, oldVal, newVal) -> {
            applyFilters();
            showIdSuggestions(newVal);
        });

        // 5. Live search & department filter listeners
        searchField.textProperty().addListener((obs, oldVal, newVal) -> applyFilters());
        departmentFilter.valueProperty().addListener((obs, oldVal, newVal) -> applyFilters());

        // 6. Disable Delete button until a row is selected
        deleteButton.disableProperty().bind(employeeTable.getSelectionModel().selectedItemProperty().isNull());
    }

    public void setManager(Manager manager) {
        this.manager = manager;
        this.backingList = manager.getEmployees();
        masterData.setAll(ViewEmployee.viewAll(backingList));
        refreshDepartmentFilter();
    }

    private final ContextMenu suggestionsPopup = new ContextMenu();

    private void showIdSuggestions(String query) {
        if (manager == null || query == null || query.trim().isEmpty()) {
            suggestionsPopup.hide();
            return;
        }

        // بياخد الاقتراحات جاهزة من Manager
        ArrayList<Employee> matches = manager.searchEmployees(query, "All departments");
        if (matches.isEmpty()) {
            suggestionsPopup.hide();
            return;
        }

        suggestionsPopup.getItems().clear();
        for (Employee emp : matches) {
            MenuItem item = new MenuItem(emp.getId() + " - " + emp.getName());
            item.setOnAction(e -> {
                searchField.setText(String.valueOf(emp.getId()));
                searchField.positionCaret(searchField.getText().length());
                suggestionsPopup.hide();
            });
            suggestionsPopup.getItems().add(item);
        }

        if (!suggestionsPopup.isShowing()) {
            suggestionsPopup.show(searchField, Side.BOTTOM, 0, 0);
        }
    }


    private void applyFilters() {
        if (manager == null) return;

        String query = searchField.getText();
        String selectedDept = departmentFilter.getValue();

        ArrayList<Employee> results = manager.searchEmployees(query, selectedDept);
        masterData.setAll(results);
    }

    private void refreshDepartmentFilter() {
        String currentSelection = departmentFilter.getValue();
        List<String> departments = ViewEmployee.departmentNames(backingList);
        departmentFilter.setItems(FXCollections.observableArrayList(departments));
        if (currentSelection != null && departments.contains(currentSelection)) {
            departmentFilter.setValue(currentSelection);
        } else {
            departmentFilter.setValue(ViewEmployee.ALL_DEPARTMENTS);
        }
    }

    @FXML
    private void handleDelete() {
        if(manager==null)
            return;
        Employee selected = employeeTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Deletion");
        confirm.setHeaderText(null);
        confirm.setContentText(DeleteEmployee.confirmationMessage(selected));
        confirm.getDialogPane().getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                boolean removed = manager.deleteUser(selected.getId());
                if (removed) {
                    masterData.remove(selected);
                    refreshDepartmentFilter();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        }
    }

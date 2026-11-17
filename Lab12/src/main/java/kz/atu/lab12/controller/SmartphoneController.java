package kz.atu.lab12.controller;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import kz.atu.lab12.model.Smartphone;
import kz.atu.lab12.repository.SmartphoneRepository;

import java.sql.SQLException;

public class SmartphoneController {

    @FXML private TableView<Smartphone> tablePhones;
    @FXML private TableColumn<Smartphone, Number> colId, colPrice;
    @FXML private TableColumn<Smartphone, String> colBrand, colModel, colCpu, colRam, colCamera, colBattery, colDisplay;

    @FXML private ComboBox<String> comboBrand;
    @FXML private TextField txtModel, txtPrice, txtCpu, txtRam, txtCamera, txtBattery, txtDisplay, txtSearch;
    @FXML private Label lblStatus;

    private final SmartphoneRepository repository = new SmartphoneRepository();
    private final ObservableList<Smartphone> items = FXCollections.observableArrayList();
    private FilteredList<Smartphone> filteredItems;

    @FXML
    public void initialize() {
        comboBrand.setItems(FXCollections.observableArrayList(
                "Apple", "Samsung", "Xiaomi", "Google", "Huawei", "Oppo", "Vivo", "Realme"
        ));

        colId.setCellValueFactory(data -> new ReadOnlyObjectWrapper<>(data.getValue().id()));
        colBrand.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().brand()));
        colModel.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().model()));
        colPrice.setCellValueFactory(data -> new ReadOnlyObjectWrapper<>(data.getValue().price()));
        colCpu.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().cpu()));
        colRam.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().ram()));
        colCamera.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().camera()));
        colBattery.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().battery()));
        colDisplay.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().display()));

        filteredItems = new FilteredList<>(items, s -> true);
        tablePhones.setItems(filteredItems);

        // Принудительно делаем текст в ячейках белым
        tablePhones.setStyle("-fx-text-fill: white; -fx-control-inner-background: #1e1e1e;");

        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> {
            String query = newVal.trim().toLowerCase();
            filteredItems.setPredicate(s ->
                    s.brand().toLowerCase().contains(query) ||
                            s.model().toLowerCase().contains(query)
            );
        });

        tablePhones.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, selected) -> {
            if (selected != null) {
                comboBrand.setValue(selected.brand());
                txtModel.setText(selected.model());
                txtPrice.setText(String.valueOf(selected.price()));
                txtCpu.setText(selected.cpu());
                txtRam.setText(selected.ram());
                txtCamera.setText(selected.camera());
                txtBattery.setText(selected.battery());
                txtDisplay.setText(selected.display());
            }
        });

        try {
            repository.initializeDatabase();
            refresh();
        } catch (SQLException e) {
            showError("Не удалось открыть базу данных");
            e.printStackTrace();
        }
    }

    private void refresh() throws SQLException {
        items.setAll(repository.findAll());
        lblStatus.setText("Записей: " + items.size());
    }

    private void validateInputs() {
        if (comboBrand.getValue() == null || comboBrand.getValue().isEmpty() || txtModel.getText().trim().isEmpty()) {
            throw new IllegalArgumentException("Выберите бренд и заполните модель");
        }
        try {
            double price = Double.parseDouble(txtPrice.getText().trim().replace(',', '.'));
            if (price < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Цена должна быть положительным числом");
        }
    }

    @FXML
    private void onAdd() {
        try {
            validateInputs();
            repository.insert(comboBrand.getValue(), txtModel.getText().trim(), Double.parseDouble(txtPrice.getText().trim().replace(',', '.')),
                    txtCpu.getText().trim(), txtRam.getText().trim(), txtCamera.getText().trim(), txtBattery.getText().trim(), txtDisplay.getText().trim());
            refresh();
            clearFields();
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
        } catch (SQLException e) {
            showError("Ошибка сохранения в БД");
        }
    }

    @FXML
    private void onUpdate() {
        Smartphone selected = tablePhones.getSelectionModel().getSelectedItem();
        if (selected == null) { showError("Выберите запись для изменения"); return; }
        try {
            validateInputs();
            repository.update(selected.id(), comboBrand.getValue(), txtModel.getText().trim(), Double.parseDouble(txtPrice.getText().trim().replace(',', '.')),
                    txtCpu.getText().trim(), txtRam.getText().trim(), txtCamera.getText().trim(), txtBattery.getText().trim(), txtDisplay.getText().trim());
            refresh();
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
        } catch (SQLException e) {
            showError("Ошибка обновления в БД");
        }
    }

    @FXML
    private void onDelete() {
        Smartphone selected = tablePhones.getSelectionModel().getSelectedItem();
        if (selected == null) { showError("Выберите запись для удаления"); return; }
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Удалить " + selected.brand() + " " + selected.model() + "?", ButtonType.OK, ButtonType.CANCEL);
        if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try { repository.delete(selected.id()); refresh(); clearFields(); } catch (SQLException e) { showError("Ошибка удаления"); }
        }
    }

    @FXML
    private void onRefresh() {
        try { refresh(); } catch (SQLException e) { showError("Ошибка чтения БД"); }
    }

    private void clearFields() {
        comboBrand.setValue(null); txtModel.clear(); txtPrice.clear();
        txtCpu.clear(); txtRam.clear(); txtCamera.clear(); txtBattery.clear(); txtDisplay.clear();
        tablePhones.getSelectionModel().clearSelection();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message, ButtonType.OK);
        alert.setHeaderText(null); alert.showAndWait();
    }
}
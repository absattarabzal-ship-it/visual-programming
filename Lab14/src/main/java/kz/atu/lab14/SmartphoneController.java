package kz.atu.lab14;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

public class SmartphoneController {

    private static final String DEFAULT_FIELD_STYLE =
            "-fx-background-color: #0f1116; -fx-text-fill: #ffffff; -fx-prompt-text-fill: #6e7681; -fx-border-color: #30363d; -fx-border-radius: 6; -fx-background-radius: 6;";
    private static final String ERROR_FIELD_STYLE =
            "-fx-background-color: #1b1114; -fx-text-fill: #ffffff; -fx-prompt-text-fill: #8e6b70; -fx-border-color: #ef4444; -fx-border-width: 1.5; -fx-border-radius: 6; -fx-background-radius: 6;";
    private static final String DEFAULT_COMBO_STYLE =
            "-fx-background-color: #0f1116; -fx-border-color: #30363d; -fx-border-radius: 6;";
    private static final String ERROR_COMBO_STYLE =
            "-fx-background-color: #1b1114; -fx-border-color: #ef4444; -fx-border-width: 1.5; -fx-border-radius: 6;";

    @FXML private TextField txtModel;
    @FXML private ComboBox<String> cmbBrand;
    @FXML private ComboBox<String> cmbStorage;
    @FXML private TextField txtColor;
    @FXML private TextField txtPrice;

    @FXML private Label lblModelError;
    @FXML private Label lblBrandError;
    @FXML private Label lblStorageError;
    @FXML private Label lblColorError;
    @FXML private Label lblPriceError;

    @FXML private Button btnAdd;
    @FXML private Button btnUpdate;
    @FXML private Button btnClear;
    @FXML private Button btnDelete;
    @FXML private Button btnResetFilter;

    @FXML private TextField txtSearch;
    @FXML private ComboBox<String> cmbFilterBrand;
    @FXML private Label lblCount;
    @FXML private Label lblStatus;

    @FXML private TableView<Smartphone> tblSmartphones;
    @FXML private TableColumn<Smartphone, String> colModel;
    @FXML private TableColumn<Smartphone, String> colBrand;
    @FXML private TableColumn<Smartphone, String> colStorage;
    @FXML private TableColumn<Smartphone, String> colColor;
    @FXML private TableColumn<Smartphone, String> colPrice;

    private final SmartphoneService service = new SmartphoneService();
    private final ObservableList<Smartphone> tableItems = FXCollections.observableArrayList();
    private final DecimalFormat priceFormatter;

    public SmartphoneController() {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        symbols.setGroupingSeparator(' ');
        priceFormatter = new DecimalFormat("#,##0.##", symbols);
    }

    @FXML
    public void initialize() {
        configureAccessibilityAndHints();
        setupComboBoxes();
        setupTableColumns();
        setupSearchAndFilterListeners();
        setupSelectionListener();
        refreshTable();
    }

    private void configureAccessibilityAndHints() {
        txtModel.setPromptText("Например: Galaxy S26 Ultra");
        txtModel.setAccessibleText("Поле ввода модели смартфона");

        cmbBrand.setPromptText("Выберите бренд");
        cmbBrand.setAccessibleText("Выбор бренда смартфона");

        cmbStorage.setPromptText("Выберите объём памяти");
        cmbStorage.setAccessibleText("Выбор объёма встроенной памяти");

        txtColor.setPromptText("Например: Титановый чёрный");
        txtColor.setAccessibleText("Поле ввода цвета корпуса");

        txtPrice.setPromptText("От 50000 до 2500000");
        txtPrice.setAccessibleText("Цена смартфона в тенге от 50000 до 2500000");

        txtSearch.setPromptText("Поиск по модели или цвету...");
        txtSearch.setAccessibleText("Поиск смартфонов по модели или цвету");

        btnAdd.setAccessibleText("Добавить смартфон в каталог");
        btnUpdate.setAccessibleText("Сохранить изменения выбранного смартфона");
        btnDelete.setAccessibleText("Удалить выбранный смартфон");
        btnClear.setAccessibleText("Очистить форму ввода");
    }

    private void setupComboBoxes() {
        cmbBrand.setItems(FXCollections.observableArrayList("Samsung", "Apple", "Xiaomi", "Google", "Honor"));
        cmbStorage.setItems(FXCollections.observableArrayList("128 ГБ", "256 ГБ", "512 ГБ", "1 ТБ"));

        cmbFilterBrand.setItems(FXCollections.observableArrayList("Все бренды", "Samsung", "Apple", "Xiaomi", "Google", "Honor"));
        cmbFilterBrand.getSelectionModel().selectFirst();
    }

    private void setupTableColumns() {
        colModel.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getModel()));
        colBrand.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getBrand()));
        colStorage.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getStorage()));
        colColor.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getColor()));
        colPrice.setCellValueFactory(data ->
                new SimpleStringProperty(priceFormatter.format(data.getValue().getPriceKzt()) + " ₸"));

        tblSmartphones.setItems(tableItems);
    }

    private void setupSearchAndFilterListeners() {
        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> refreshTable());
        cmbFilterBrand.valueProperty().addListener((obs, oldVal, newVal) -> refreshTable());
    }

    private void setupSelectionListener() {
        tblSmartphones.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, selected) -> {
            if (selected != null) {
                clearErrors();
                txtModel.setText(selected.getModel());
                cmbBrand.setValue(selected.getBrand());
                cmbStorage.setValue(selected.getStorage());
                txtColor.setText(selected.getColor());
                txtPrice.setText(formatPlainNumber(selected.getPriceKzt()));
            }
        });
    }

    @FXML
    private void onAddClick() {
        clearErrors();
        ParsedInput input = validateAndParseForm();
        if (input == null) {
            setStatusError("Проверьте выделенные поля формы");
            return;
        }

        try {
            service.addSmartphone(input.model, input.brand, input.storage, input.color, input.priceKzt);
            refreshTable();
            clearForm();
            setStatusOk("Добавлен: " + input.brand + " " + input.model + " (" + input.storage + ")");
        } catch (IllegalArgumentException ex) {
            setStatusError(ex.getMessage());
        }
    }

    @FXML
    private void onUpdateClick() {
        clearErrors();
        Smartphone selected = tblSmartphones.getSelectionModel().getSelectedItem();
        if (selected == null) {
            setStatusError("Выберите запись в таблице для сохранения изменений");
            return;
        }

        ParsedInput input = validateAndParseForm();
        if (input == null) {
            setStatusError("Исправьте ошибки в форме перед сохранением");
            return;
        }

        int actualIndex = service.getAll().indexOf(selected);
        try {
            service.updateSmartphone(actualIndex, input.model, input.brand, input.storage, input.color, input.priceKzt);
            refreshTable();
            setStatusOk("Обновлена запись: " + input.brand + " " + input.model);
        } catch (IllegalArgumentException ex) {
            setStatusError(ex.getMessage());
        }
    }

    @FXML
    private void onDeleteClick() {
        Smartphone selected = tblSmartphones.getSelectionModel().getSelectedItem();
        if (selected == null) {
            setStatusError("Выберите смартфон в таблице для удаления");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Подтверждение удаления");
        alert.setHeaderText("Удалить выбранный смартфон?");
        alert.setContentText(selected.getBrand() + " " + selected.getModel() + " (" + selected.getStorage() + ")");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            service.deleteSmartphone(selected);
            refreshTable();
            clearForm();
            setStatusOk("Запись удалена");
        } else {
            setStatusOk("Удаление отменено");
        }
    }

    @FXML
    private void onClearClick() {
        clearForm();
        clearErrors();
        tblSmartphones.getSelectionModel().clearSelection();
        setStatusOk("Форма очищена");
    }

    @FXML
    private void onResetFilterClick() {
        txtSearch.clear();
        cmbFilterBrand.getSelectionModel().selectFirst();
        refreshTable();
        setStatusOk("Фильтры сброшены");
    }

    private ParsedInput validateAndParseForm() {
        String model = txtModel.getText() == null ? "" : txtModel.getText().trim();
        if (model.length() < 2 || model.length() > 60) {
            showError(txtModel, lblModelError, "Введите модель (от 2 до 60 символов)", true);
            return null;
        }

        String brand = cmbBrand.getValue();
        if (brand == null || brand.trim().isEmpty()) {
            showError(cmbBrand, lblBrandError, "Выберите бренд из списка", false);
            return null;
        }

        String storage = cmbStorage.getValue();
        if (storage == null || storage.trim().isEmpty()) {
            showError(cmbStorage, lblStorageError, "Выберите объём памяти", false);
            return null;
        }

        String color = txtColor.getText() == null ? "" : txtColor.getText().trim();
        if (color.length() < 2 || color.length() > 40) {
            showError(txtColor, lblColorError, "Укажите цвет корпуса (от 2 до 40 символов)", true);
            return null;
        }

        String rawPrice = txtPrice.getText() == null ? "" : txtPrice.getText().trim().replace(" ", "").replace(',', '.');
        if (rawPrice.isEmpty()) {
            showError(txtPrice, lblPriceError, "Введите цену в тенге (от 50 000 до 2 500 000)", true);
            return null;
        }

        double priceKzt;
        try {
            priceKzt = Double.parseDouble(rawPrice);
        } catch (NumberFormatException ex) {
            showError(txtPrice, lblPriceError, "Некорректный формат цены: введите число без букв", true);
            return null;
        }

        if (!Double.isFinite(priceKzt) || priceKzt < SmartphoneService.MIN_PRICE_KZT || priceKzt > SmartphoneService.MAX_PRICE_KZT) {
            showError(txtPrice, lblPriceError, "Цена должна быть от 50 000 до 2 500 000 ₸", true);
            return null;
        }

        return new ParsedInput(model, brand, storage, color, priceKzt);
    }

    private void showError(Control control, Label errorLabel, String message, boolean isTextField) {
        errorLabel.setText(message);
        control.setStyle(isTextField ? ERROR_FIELD_STYLE : ERROR_COMBO_STYLE);
        control.requestFocus();
    }

    private void clearErrors() {
        lblModelError.setText("");
        lblBrandError.setText("");
        lblStorageError.setText("");
        lblColorError.setText("");
        lblPriceError.setText("");

        txtModel.setStyle(DEFAULT_FIELD_STYLE);
        txtColor.setStyle(DEFAULT_FIELD_STYLE);
        txtPrice.setStyle(DEFAULT_FIELD_STYLE);
        cmbBrand.setStyle(DEFAULT_COMBO_STYLE);
        cmbStorage.setStyle(DEFAULT_COMBO_STYLE);
    }

    private void clearForm() {
        txtModel.clear();
        cmbBrand.getSelectionModel().clearSelection();
        cmbStorage.getSelectionModel().clearSelection();
        txtColor.clear();
        txtPrice.clear();
    }

    private void refreshTable() {
        String query = txtSearch.getText() == null ? "" : txtSearch.getText().trim().toLowerCase();
        String selectedBrand = cmbFilterBrand.getValue();

        List<Smartphone> filtered = service.getAll().stream()
                .filter(s -> {
                    boolean matchesBrand = selectedBrand == null
                            || "Все бренды".equals(selectedBrand)
                            || s.getBrand().equalsIgnoreCase(selectedBrand);
                    boolean matchesQuery = query.isEmpty()
                            || s.getModel().toLowerCase().contains(query)
                            || s.getColor().toLowerCase().contains(query)
                            || s.getStorage().toLowerCase().contains(query);
                    return matchesBrand && matchesQuery;
                })
                .collect(Collectors.toList());

        tableItems.setAll(filtered);
        lblCount.setText("Моделей: " + filtered.size() + " / " + service.getAll().size());
    }

    private void setStatusOk(String text) {
        lblStatus.setStyle("-fx-text-fill: #4ade80;");
        lblStatus.setText(text);
    }

    private void setStatusError(String text) {
        lblStatus.setStyle("-fx-text-fill: #f87171;");
        lblStatus.setText(text);
    }

    private String formatPlainNumber(double value) {
        if (value == Math.rint(value)) {
            return Long.toString((long) value);
        }
        return Double.toString(value);
    }

    private static final class ParsedInput {
        final String model;
        final String brand;
        final String storage;
        final String color;
        final double priceKzt;

        ParsedInput(String model, String brand, String storage, String color, double priceKzt) {
            this.model = model;
            this.brand = brand;
            this.storage = storage;
            this.color = color;
            this.priceKzt = priceKzt;
        }
    }
}
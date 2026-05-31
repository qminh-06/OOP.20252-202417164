package com.hw14.controller;

import java.time.format.DateTimeFormatter;

import com.hw14.model.DateModel;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;

public class DateController {
    @FXML private ComboBox<String> formatCombo;
    @FXML private Label selectedDateLabel;
    @FXML private DatePicker datePicker;
    @FXML private TextField xField;
    @FXML private RadioButton afterRadio;
    @FXML private RadioButton beforeRadio;
    @FXML private RadioButton daysRadio;
    @FXML private RadioButton monthsRadio;
    @FXML private RadioButton yearsRadio;
    @FXML private Label errorLabel;
    @FXML private Button applyBtn;
    @FXML private Label resultLabel;

    private final DateModel model = new DateModel();

    @FXML
    public void initialize() {
        formatCombo.getItems().addAll("dd/MM/yyyy", "MM/dd/yyyy", "dd.MM.yyyy", "yyyy-MM-dd");

        formatCombo.valueProperty().bindBidirectional(model.dateFormatProperty());
        datePicker.valueProperty().bindBidirectional(model.selectedDateProperty());
        selectedDateLabel.textProperty().bind(Bindings.createStringBinding(() -> {
                if (model.selectedDateProperty().get() == null) return "";
                return model.selectedDateProperty().get().format(DateTimeFormatter.ofPattern(model.dateFormatProperty().get()));
            }, 
            model.selectedDateProperty(), model.dateFormatProperty())
        );
        xField.textProperty().addListener((obs, oldVal, newVal) -> {
            try {
                int val = Integer.parseInt(newVal);
                if (val <= 0) throw new NumberFormatException();
                errorLabel.setText("");
                applyBtn.setDisable(false);
            } catch (NumberFormatException e) {
                errorLabel.setText("Please enter a positive integer.");
                applyBtn.setDisable(true);
            }
        });
        afterRadio.setSelected(true);
        daysRadio.setSelected(true);
        applyBtn.setDisable(true);
    }

    @FXML
    private void handleApply() {
        int x = Integer.parseInt(xField.getText());
        String direction = afterRadio.isSelected() ? "After" : "Before";
        String unit = daysRadio.isSelected() ? "Days" : monthsRadio.isSelected() ? "Months" : "Years";
        model.calculate(x, direction, unit);

        String fmt = model.dateFormatProperty().get();
        resultLabel.setText(model.resultDateProperty().get().format(DateTimeFormatter.ofPattern(fmt)));
    }
}
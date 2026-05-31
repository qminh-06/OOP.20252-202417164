package com.hw14.model;

import java.time.LocalDate;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class DateModel {
    private final ObjectProperty<LocalDate> selectedDate = new SimpleObjectProperty<>(LocalDate.now());
    private final ObjectProperty<LocalDate> resultDate = new SimpleObjectProperty<>();
    private final StringProperty dateFormat = new SimpleStringProperty("dd/MM/yyyy");
    public void calculate(int x, String direction, String unit) {
        LocalDate base = selectedDate.get();
        LocalDate result;
        switch (unit) {
            case "Days":
                result = direction.equals("After") ? base.plusDays(x): base.minusDays(x);
                break;
            case "Months":
                result = direction.equals("After") ? base.plusMonths(x) : base.minusMonths(x);
                break;
            case "Years":
                result = direction.equals("After") ? base.plusYears(x) : base.minusYears(x);
                break;
            default:
                result = base;
        }
        resultDate.set(result);
    }
    public ObjectProperty<LocalDate> selectedDateProperty() {
        return selectedDate;
    }
    public ObjectProperty<LocalDate> resultDateProperty() {
        return resultDate;
    }

    public StringProperty dateFormatProperty() {
        return dateFormat;
    }
}
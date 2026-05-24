package dateapp;

import java.time.format.DateTimeFormatter;

public class DateController {
    private DateModel model;
    private DateView view;
    private DateTimeFormatter formatter;

    public DateController(DateModel model, DateView view) {
        this.model = model;
        this.view = view;
        formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        updateView();
        initController();
    }

    private void initController() {
        view.plusDaysButton.addActionListener(e -> handleInput("PLUS_DAYS"));
        view.minusDaysButton.addActionListener(e -> handleInput("MINUS_DAYS"));
        view.plusMonthsButton.addActionListener(e -> handleInput("PLUS_MONTHS"));
        view.minusMonthsButton.addActionListener(e -> handleInput("MINUS_MONTHS"));
    }

    private void handleInput(String action) {
        String text = view.inputField.getText();
        if (text.isEmpty()) {
            view.showMessage("Input is empty");
            return;
        }
        int x;
        try {
            x = Integer.parseInt(text);
        } catch (NumberFormatException e) {
            view.showMessage("Input must be numeric");
            return;
        }
        if (x < 0) {
            view.showMessage("Negative numbers are not allowed");
            return;
        }
        if (x > 1000000) {
            view.showMessage("Input value is too large");
            return;
        }

        switch (action) {
            case "PLUS_DAYS" -> model.plusDays(x);
            case "MINUS_DAYS" -> model.minusDays(x);
            case "PLUS_MONTHS" -> model.plusMonths(x);
            case "MINUS_MONTHS" -> model.minusMonths(x);
        }

        updateView();
        view.showMessage("Success");
    }
    private void updateView() {
        view.updateDate(
                model.getCurrentDate().format(formatter)
        );
    }
}
package dateapp;

import java.time.LocalDate;

public class DateModel {
    private LocalDate currentDate;
    public DateModel() {
        currentDate = LocalDate.now();
    }
    public LocalDate getCurrentDate() {
        return currentDate;
    }
    public void plusDays(int x) {
        currentDate = currentDate.plusDays(x);
    }
    public void minusDays(int x) {
        currentDate = currentDate.minusDays(x);
    }
    public void plusMonths(int x) {
        currentDate = currentDate.plusMonths(x);
    }
    public void minusMonths(int x) {
        currentDate = currentDate.minusMonths(x);
    }
}
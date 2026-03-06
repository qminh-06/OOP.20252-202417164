import javax.swing.JOptionPane;

public class DayInMonth {
    public static void main(String[] args) {
        String monthInput;
        String yearInput;
        int month = 0;
        int year;
        int days = 0;

        monthInput = JOptionPane.showInputDialog("Enter month:");
        yearInput = JOptionPane.showInputDialog("Enter year:");

        year = Integer.parseInt(yearInput);

        if (monthInput.equals("1") || monthInput.equalsIgnoreCase("January") || monthInput.equalsIgnoreCase("Jan") || monthInput.equalsIgnoreCase("Jan."))
            month = 1;
        else if (monthInput.equals("2") || monthInput.equalsIgnoreCase("February") || monthInput.equalsIgnoreCase("Feb") || monthInput.equalsIgnoreCase("Feb."))
            month = 2;
        else if (monthInput.equals("3") || monthInput.equalsIgnoreCase("March") || monthInput.equalsIgnoreCase("Mar") || monthInput.equalsIgnoreCase("Mar."))
            month = 3;
        else if (monthInput.equals("4") || monthInput.equalsIgnoreCase("April") || monthInput.equalsIgnoreCase("Apr") || monthInput.equalsIgnoreCase("Apr."))
            month = 4;
        else if (monthInput.equals("5") || monthInput.equalsIgnoreCase("May"))
            month = 5;
        else if (monthInput.equals("6") || monthInput.equalsIgnoreCase("June") || monthInput.equalsIgnoreCase("Jun") || monthInput.equalsIgnoreCase("Jun."))
            month = 6;
        else if (monthInput.equals("7") || monthInput.equalsIgnoreCase("July") || monthInput.equalsIgnoreCase("Jul") || monthInput.equalsIgnoreCase("Jul."))
            month = 7;
        else if (monthInput.equals("8") || monthInput.equalsIgnoreCase("August") || monthInput.equalsIgnoreCase("Aug") || monthInput.equalsIgnoreCase("Aug."))
            month = 8;
        else if (monthInput.equals("9") || monthInput.equalsIgnoreCase("September") || monthInput.equalsIgnoreCase("Sep") || monthInput.equalsIgnoreCase("Sep."))
            month = 9;
        else if (monthInput.equals("10") || monthInput.equalsIgnoreCase("October") || monthInput.equalsIgnoreCase("Oct") || monthInput.equalsIgnoreCase("Oct."))
            month = 10;
        else if (monthInput.equals("11") || monthInput.equalsIgnoreCase("November") || monthInput.equalsIgnoreCase("Nov") || monthInput.equalsIgnoreCase("Nov."))
            month = 11;
        else if (monthInput.equals("12") || monthInput.equalsIgnoreCase("December") || monthInput.equalsIgnoreCase("Dec") || monthInput.equalsIgnoreCase("Dec."))
            month = 12;

        boolean leapYear = false;

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            leapYear = true;
        }
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                days = 31;
                break;

            case 4: case 6: case 9: case 11:
                days = 30;
                break;

            case 2:
                if (leapYear)
                    days = 29;
                else
                    days = 28;
                break;

            default:
                JOptionPane.showMessageDialog(null, "Invalid month!");
                System.exit(0);
        }
        JOptionPane.showMessageDialog(null, "Number of days: " + days);
        System.exit(0);
    }
}
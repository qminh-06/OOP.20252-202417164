import javax.swing.JOptionPane;

public class CalculateTwoNumbers {
    public static void main(String[] args) {

        String input1, input2;
        double num1, num2;
        double sum, difference, product, quotient;

        input1 = JOptionPane.showInputDialog("First number:");
        input2 = JOptionPane.showInputDialog("Second number:");

        num1 = Double.parseDouble(input1);
        num2 = Double.parseDouble(input2);

        sum = num1 + num2;
        difference = num1 - num2;
        product = num1 * num2;

        if (num2 != 0) {
            quotient = num1 / num2;
            JOptionPane.showMessageDialog(null, "Sum: " + sum + "\nDifference: " + difference + "\nProduct: " + product + "\nQuotient: " + quotient);
        } else {
            JOptionPane.showMessageDialog(null, "Sum: " + sum + "\nDifference: " + difference + "\nProduct: " + product +"\nCannot divide by zero");
        }
        System.exit(0);
    }
}

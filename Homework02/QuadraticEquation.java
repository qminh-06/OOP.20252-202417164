import javax.swing.JOptionPane;

public class QuadraticEquation {
    public static void main(String[] args) {
        String inputA, inputB, inputC;
        double a, b, c;
        double delta, x1, x2;

        inputA = JOptionPane.showInputDialog("Enter a:");
        inputB = JOptionPane.showInputDialog("Enter b:");
        inputC = JOptionPane.showInputDialog("Enter c:");

        a = Double.parseDouble(inputA);
        b = Double.parseDouble(inputB);
        c = Double.parseDouble(inputC);

        if (a == 0) {
            JOptionPane.showMessageDialog(null, "This is not a quadratic equation");
        } else {
            delta = b * b - 4 * a * c;

            if (delta < 0) {
                JOptionPane.showMessageDialog(null, "No real solution");
            } else if (delta == 0) {
                x1 = -b / (2 * a);
                JOptionPane.showMessageDialog(null, "Double root x = " + x1);
            } else {
                x1 = (-b + Math.sqrt(delta)) / (2 * a);
                x2 = (-b - Math.sqrt(delta)) / (2 * a);

                JOptionPane.showMessageDialog(null,
                        "x1 = " + x1 + "\nx2 = " + x2);
            }
        }
        System.exit(0);
    }
}
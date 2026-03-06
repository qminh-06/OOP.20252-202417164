import javax.swing.JOptionPane;

public class LinearEquation {
    public static void main(String[] args) {

        String inputA, inputB;
        double a, b, x;

        inputA = JOptionPane.showInputDialog("Enter a:");
        inputB = JOptionPane.showInputDialog("Enter b:");

        a = Double.parseDouble(inputA);
        b = Double.parseDouble(inputB);

        if (a == 0) {
            if (b == 0) {
                JOptionPane.showMessageDialog(null, "Infinite solutions");
            } else {
                JOptionPane.showMessageDialog(null, "No solution");
            }
        } else {
            x = -b / a;
            JOptionPane.showMessageDialog(null, "Solution x = " + x);
        }
        System.exit(0);
    }
}
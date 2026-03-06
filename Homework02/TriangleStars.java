import javax.swing.JOptionPane;

public class TriangleStars {
    public static void main(String[] args) {
        String input;
        int n, i, j;
        String result = "";
        input = JOptionPane.showInputDialog("Enter height:");
        n = Integer.parseInt(input);

        for (i = 1; i <= n; i++) {
            for (j = 1; j <= i; j++) {
                result = result + "*";
            }
            result = result + "\n";
        }
        JOptionPane.showMessageDialog(null, result);
        System.exit(0);
    }
}
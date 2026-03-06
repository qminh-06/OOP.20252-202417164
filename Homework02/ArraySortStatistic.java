import javax.swing.JOptionPane;

public class ArraySortStatistic {
    public static void main(String[] args) {
        String input;
        int n, i, j, temp;
        int sum = 0;
        double avg;

        input = JOptionPane.showInputDialog("Enter number of elements:");
        n = Integer.parseInt(input);

        int[] arr = new int[n];
        for (i = 0; i < n; i++) {
            input = JOptionPane.showInputDialog("Enter element " + (i + 1));
            arr[i] = Integer.parseInt(input);
            sum = sum + arr[i];
        }

        for (i = 0; i < n - 1; i++) {
            for (j = i + 1; j < n; j++) {
                if (arr[i] > arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        avg = (double) sum / n;

        String result = "Sorted array: ";
        for (i = 0; i < n; i++) {
            result = result + arr[i] + " ";
        }
        result = result + "\nSum = " + sum;
        result = result + "\nAverage = " + avg;
        JOptionPane.showMessageDialog(null, result);
        System.exit(0);
    }
}
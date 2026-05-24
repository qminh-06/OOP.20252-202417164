package dateapp;

import java.awt.*;
import javax.swing.*;

public class DateView extends JFrame {
    public JTextField dateField;
    public JTextField inputField;
    public JButton minusDaysButton;
    public JButton plusDaysButton;
    public JButton minusMonthsButton;
    public JButton plusMonthsButton;
    public JLabel messageLabel;
    public DateView() {
        setTitle("Date Display MVC");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initUI();
        setVisible(true);
    }

    private void initUI() {

        // Date field
        dateField = new JTextField();
        dateField.setEditable(false);
        dateField.setFont(new Font("Arial", Font.BOLD, 20));
        dateField.setHorizontalAlignment(JTextField.CENTER);

        // Input field
        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 18));

        // Buttons
        minusDaysButton = new JButton("- Days");
        plusDaysButton = new JButton("+ Days");
        minusMonthsButton = new JButton("- Months");
        plusMonthsButton = new JButton("+ Months");

        // Set button font
        Font buttonFont = new Font("Arial", Font.BOLD, 16);
        minusDaysButton.setFont(buttonFont);
        plusDaysButton.setFont(buttonFont);
        minusMonthsButton.setFont(buttonFont);
        plusMonthsButton.setFont(buttonFont);

        // Message label
        messageLabel = new JLabel("");
        messageLabel.setHorizontalAlignment(JLabel.CENTER);
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        // Main panel
        JPanel panel = new JPanel();
        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );
        panel.setLayout(new GridLayout(4, 2, 10, 10));
        // Add components
        panel.add(new JLabel("Current Date:"));
        panel.add(dateField);
        panel.add(new JLabel("Enter number x:"));
        panel.add(inputField);
        panel.add(minusDaysButton);
        panel.add(plusDaysButton);
        panel.add(minusMonthsButton);
        panel.add(plusMonthsButton);

        // Layout
        setLayout(new BorderLayout(10, 10));
        add(panel, BorderLayout.CENTER);
        add(messageLabel, BorderLayout.SOUTH);
    }

    public void updateDate(String date) {
        dateField.setText(date);
    }

    public void showMessage(String message) {
        messageLabel.setText(message);
    }
}
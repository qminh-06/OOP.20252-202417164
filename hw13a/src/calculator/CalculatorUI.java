package calculator;

import java.awt.*;
import javax.swing.*;

public class CalculatorUI extends JFrame {

    private JTextField display;

    private double firstNumber;

    private String operator;

    private CalculatorLogic logic;

    public CalculatorUI() {

        logic = new CalculatorLogic();

        setTitle("Mini Calculator");

        setSize(450, 550);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setResizable(false);

        initUI();

        setVisible(true);
    }

    private void initUI() {

        // Display
        display = new JTextField();

        display.setFont(new Font("Arial", Font.BOLD, 30));

        display.setHorizontalAlignment(JTextField.RIGHT);

        display.setEditable(false);

        display.setPreferredSize(new Dimension(400, 70));

        // Button Panel
        JPanel panel = new JPanel();

        panel.setLayout(new GridLayout(0, 4, 10, 10));

        String[] buttons = {

                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "%", "=", "+",
                "C", "DEL"
        };

        for (String text : buttons) {

            JButton btn = new JButton(text);

            btn.setFont(new Font("Arial", Font.BOLD, 20));

            btn.setFocusPainted(false);

            btn.addActionListener(e -> handleButton(text));

            panel.add(btn);
        }

        // Main Layout
        setLayout(new BorderLayout(10, 10));

        add(display, BorderLayout.NORTH);

        add(panel, BorderLayout.CENTER);

        // Padding
        ((JComponent) getContentPane()).setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
    }

    private void handleButton(String text) {

        try {

            // Number buttons
            if (Character.isDigit(text.charAt(0))) {

                display.setText(display.getText() + text);
            }

            // Operator buttons
            else if ("+-*/%".contains(text)) {

                if (display.getText().isEmpty()) {

                    return;
                }

                firstNumber =
                        Double.parseDouble(display.getText());

                operator = text;

                display.setText("");
            }

            // Equal button
            else if (text.equals("=")) {

                if (display.getText().isEmpty()) {

                    return;
                }

                double secondNumber =
                        Double.parseDouble(display.getText());

                double result =
                        logic.calculate(
                                firstNumber,
                                secondNumber,
                                operator
                        );

                // Format integer nicely
                if (result == (int) result) {

                    display.setText(
                            String.valueOf((int) result)
                    );

                } else {

                    display.setText(
                            String.valueOf(result)
                    );
                }
            }

            // Clear button
            else if (text.equals("C")) {

                display.setText("");

                firstNumber = 0;

                operator = "";
            }

            // Delete button
            else if (text.equals("DEL")) {

                String current = display.getText();

                if (!current.isEmpty()) {

                    display.setText(
                            current.substring(
                                    0,
                                    current.length() - 1
                            )
                    );
                }
            }

        } catch (Exception e) {

            display.setText("Error");
        }
    }
}
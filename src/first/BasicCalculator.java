package first;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BasicCalculator {
    private JFrame frame;
    private JTextField textField;
    private String currentInput = ""; // for storing our current input
    private double firstNumber = 0; // for storing our first number in the calculation txt box
    private String operator = "";  // for storing our operator

    public BasicCalculator() {
        // Creating the frame for the calculator
        frame = new JFrame("Calculator Application - Pralesh");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        ImageIcon icon = new ImageIcon("C:\\Users\\LENOVO\\Desktop\\LOGO_CALULATOR.png");
        frame.setIconImage(icon.getImage());

        // Creating the text field for input and result
        textField = new JTextField();
        textField.setFont(new Font("Arial", Font.PLAIN, 30));
        textField.setHorizontalAlignment(SwingConstants.RIGHT);
        frame.add(textField, BorderLayout.NORTH);

        // Create the panel for buttons
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4));

        // creating buttons labels so that we can loop it.
        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "C", "0", "=", "+"
        };

        // Adding buttons to the panel using foreach loops
        for (String buttonText : buttons) {
            JButton button = new JButton(buttonText);
            button.setFont(new Font("Arial", Font.PLAIN, 20));
            button.addActionListener(new ButtonClickListener());
            panel.add(button);
        }

        // Adding the panel to the frame
        frame.add(panel, BorderLayout.CENTER);

        // setting the frame visible.
        frame.setVisible(true);
    }

    // creating an actionListener for button clicks
    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();

            // this handles the digit or operator input
            if ("0123456789".contains(command)) {
                currentInput += command;  // adding the digit to current input
                textField.setText(currentInput);
            }
            // for clearing the input
            else if (command.equals("C")) {
                currentInput = "";  // Reset the input
                firstNumber = 0;
                operator = "";
                textField.setText(currentInput);
            }
            // this will handle when we click equal button press
            else if (command.equals("=")) {
                double secondNumber = Double.parseDouble(currentInput);
                switch (operator) {
                    case "+":
                        firstNumber += secondNumber;
                        break;
                    case "-":
                        firstNumber -= secondNumber;
                        break;
                    case "*":
                        firstNumber *= secondNumber;
                        break;
                    case "/":
                        if (secondNumber != 0) {
                            firstNumber /= secondNumber;
                        } else {
                            textField.setText("Error");
                            return;
                        }
                        break;
                }
                textField.setText(String.valueOf(firstNumber)); // dispaying the result
                currentInput = "";
                operator = "";
            }
            // Handle operator buttons (+, -, *, /)
            else {
                if (!currentInput.isEmpty()) {
                    firstNumber = Double.parseDouble(currentInput);
                    currentInput = "";
                }
                operator = command;  // storing the selected operator
            }
        }
    }

    public static void main(String[] args) {
        new BasicCalculator();
    }
}


package assignment5;
import java.util.Scanner;
import javax.swing.*;
import java.awt.*;

public class TempView {
	JTextField inputField = new JTextField(10);
    JButton cToFButton = new JButton("C → F");
    JButton fToCButton = new JButton("F → C");
    JLabel resultLabel = new JLabel("Result: ");

    public TempView() {
        cToFButton.setText("Temperature Converter");
        cToFButton.setLayout(new FlowLayout());
        cToFButton.setSize(250, 120);
        cToFButton.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        cToFButton.add(new JLabel("Temperature:"));
        cToFButton.add(inputField);
        cToFButton.add(cToFButton);
        cToFButton.add(fToCButton);
        cToFButton.add(resultLabel);

        cToFButton.setVisible(true);
    }

    public double getInput() {
        try {
            return Double.parseDouble(inputField.getText());
        } catch (NumberFormatException e) {
            return Double.NaN;
        }
    }

    public void setResult(String text) {
        resultLabel.setText("Result: " + text);
    }
}

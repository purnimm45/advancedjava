package calculator;

import java.awt.EventQueue;
import javax.swing.JFrame;

public class Calculator {

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            // Create the frame
            JFrame frame = new JFrame("Calculator- Purnima");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // Add your custom panel
            frame.add(new CalculatorPanel());

            // Set size and make visible
            frame.pack();   // Adjusts window to panel size
            frame.setLocationRelativeTo(null); // Center window
            frame.setVisible(true);
        });
    }
}
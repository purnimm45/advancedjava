import javax.swing.*;
import java.awt.*;

public class NotTheHelloWorld {
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            JFrame frame = new NotTheHelloWorldFrame();
            frame.setTitle("NotTheHelloWorld - Purnima");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}

class NotTheHelloWorldFrame extends JFrame {
    public NotTheHelloWorldFrame() {
        add(new NotTheHelloWorldComponent());
        pack();
    }
}

class NotTheHelloWorldComponent extends JComponent {
    public static final int MESSAGE_X = 75;
    public static final int MESSAGE_Y = 100;
}

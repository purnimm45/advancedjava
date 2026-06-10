import java.awt.*;
import java.awt.geom.*;
import javax.swing.*;

public class DrawTest extends JFrame {

    // Constructor to set up the frame and add the drawing component
    public DrawTest() {
        add(new DrawComponent());
        pack();
        setTitle("DrawTest- Purnima");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    // Main method to run the program
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new DrawTest());
    }
}

// Inner class for drawing shapes
class DrawComponent extends JComponent {
    public static final int DEFAULT_WIDTH = 400;
    public static final int DEFAULT_HEIGHT = 400;

    @Override
    public void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;

        double leftX = 100;
        double topY = 100;
        double width = 200;
        double height = 150;

        // Draw rectangle
        Rectangle2D rect = new Rectangle2D.Double(leftX, topY, width, height);
        g2.setColor(Color.RED);
        g2.draw(rect);

        // Draw ellipse inside rectangle
        Ellipse2D ellipse = new Ellipse2D.Double();
        ellipse.setFrame(rect);
        g2.setColor(Color.GREEN);
        g2.fill(ellipse);

        // Draw diagonal line
        g2.setColor(Color.BLACK);
        g2.draw(new Line2D.Double(leftX, topY, leftX + width, topY + height));

        // Draw circle centered on rectangle
        double centerX = rect.getCenterX();
        double centerY = rect.getCenterY();
        double radius = 150;

        Ellipse2D circle = new Ellipse2D.Double();
        circle.setFrameFromCenter(centerX, centerY, centerX + radius, centerY + radius);
        g2.setColor(Color.GRAY);
        g2.draw(circle);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
}

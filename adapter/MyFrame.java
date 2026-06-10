/*package adapter;

import javax.swing.*;

import java.awt.Dimension;
import java.awt.event.*;

public class MyFrame extends JFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MyFrame frame = new MyFrame();
            frame.addWindowListener(new Terminator());
            frame.setSize(new Dimension(200, 200));
            frame.setVisible(true);
            
        });
    }
}

class Terminator extends WindowAdapter {
    public void windowClosing(WindowEvent e) {
        System.out.println("Window is closing");
        System.exit(0);
    }
}
public void windowIconified(WindowEvent e) {
        System.out.println("window minimized");
        // System.exit
    }
    public void windowDeiconified(WindowEvent e) {
        System.out.println("window maximized");
}
        */
package platform;

import java.awt.EventQueue;

import javax.swing.JFrame;


public class PlatformTest {
      public static void main(String[] args) {
        EventQueue.invokeLater(()->{
            JFrame frame = new PlatformFrame();
            frame.setTitle("Platform Test- Purnima");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
    


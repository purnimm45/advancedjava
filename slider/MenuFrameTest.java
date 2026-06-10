package slider;

import java.awt.EventQueue;

import javax.swing.JFrame;

public class MenuFrameTest {
     public static void main(String[] args)
   {
      EventQueue.invokeLater(() -> {
         MenuFrame frame = new MenuFrame();
         frame.setTitle("MenuFrameTest- Purnima");
         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         frame.setVisible(true);
      });
    }
}

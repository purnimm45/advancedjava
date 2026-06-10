package text;

import java.awt.EventQueue;

import javax.swing.JFrame;

public class BorderFrameTest {
     public static void main(String[] args)
  {
    EventQueue.invokeLater(() -> {
      JFrame frame = new BorderFrame();
      frame.setTitle("BorderTest- Purnima");
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setVisible(true);
    });
  }
    
}

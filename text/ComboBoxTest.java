package text;

import java.awt.EventQueue;

import javax.swing.JFrame;

public class ComboBoxTest {
      public static void main(String[] args)
  {
    EventQueue.invokeLater(() -> {
      JFrame frame = new ComboBoxFrame();
      frame.setTitle("ComboBoxTest- Purnima");
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setVisible(true);
    });
  }
}


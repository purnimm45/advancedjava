package text;
import java.awt.*;
import javax.swing.*;

public class CheckBoxTest {


  public static void main(String[] args)
  {
    EventQueue.invokeLater(() -> {
      JFrame frame = new CheckBoxFrame();
      frame.setTitle("Checkbox- Purnima");
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setVisible(true);
    });
  }
}



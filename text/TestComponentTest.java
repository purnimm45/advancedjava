package text;

import java.awt.EventQueue;

import javax.swing.JFrame;

public class TestComponentTest {
      public static void main(String[] args) {
        EventQueue.invokeLater(()->{
            JFrame frame = new TextComponentFrame();
            frame.setTitle("TextComponent- Purnima");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}

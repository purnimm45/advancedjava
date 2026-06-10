package platform;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class PlatformFrame extends JFrame {
    private JPanel buttonPanel;

    public PlatformFrame() {
        buttonPanel = new JPanel();
        UIManager.LookAndFeelInfo[] infos = UIManager.getInstalledLookAndFeels();

        for(UIManager.LookAndFeelInfo info: infos)
        makeButton(info.getName(), info.getClassName());

        add(buttonPanel);
        pack();
    }

    private void makeButton(String name, String className) {
        //add button
        JButton jButton = new JButton(name);
        buttonPanel.add(jButton);

        //set button action
        jButton.addActionListener(event -> {
            try {
                UIManager.setLookAndFeel(className);
                SwingUtilities.updateComponentTreeUI(this);
                pack();
            }catch (Exception e) {
                //System.out.println("e =" + e.getMessage());
                e.printStackTrace();
            }
        });
    }
}
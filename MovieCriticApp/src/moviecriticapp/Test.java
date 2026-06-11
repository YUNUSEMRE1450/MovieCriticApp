package moviecriticapp;


import javax.swing.*;

public class Test {

    public static void main(String args[]) {
        try {

            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {

            ex.printStackTrace();
        }


        java.awt.EventQueue.invokeLater(() -> {

            new ChildMainFrame(3).setVisible(true);
        });
    }
} 
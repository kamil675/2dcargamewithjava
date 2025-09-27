import javax.swing.*;

public class AppFrame extends JFrame {
    public AppFrame() {
        this.setTitle("2D Car Game");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.add(new AppPanel());
        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }
}

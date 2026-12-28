package src.assistant;
import javax.swing.JFrame;

public class Gui {
    static JFrame frame;

    public static JFrame main() {
        window();
        return frame;
    }

    public static void window() {
        frame = new JFrame();
        frame.setSize(50, 50);
        frame.setUndecorated(true);
        frame.setAlwaysOnTop(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setFocusableWindowState(false);
        frame.setVisible(true);
    }
}

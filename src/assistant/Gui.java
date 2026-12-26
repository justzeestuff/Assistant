package src.assistant;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.util.Random;
import javax.swing.JFrame;

public class Gui {
    static JFrame frame = new JFrame();

    public static void main(String[] args) {   
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();

        frame.setSize(100, 100);
        frame.setUndecorated(true);
        //  frame.setLocationRelativeTo(null);
        frame.setAlwaysOnTop(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        movement();

        frame.setVisible(true);
    }   

    public static void movement(){
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int XMax = screen.width - frame.getWidth() + 1;
        int YMax = screen.height - frame.getHeight() + 1;

        Random random = new Random();
        int x = random.nextInt(XMax);
        int y = random.nextInt(YMax);

        frame.setLocation(x, y);
    }
    
}

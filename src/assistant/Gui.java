package src.assistant;

import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;

public class Gui {
    static JFrame frame;
    static boolean dragging = false;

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
        
        MouseAdapter dragAndDrop = dragAndDrop();
        frame.addMouseListener(dragAndDrop);
        frame.addMouseMotionListener(dragAndDrop);

        frame.setVisible(true);
    }

    public static MouseAdapter dragAndDrop() {
        return new MouseAdapter() {
            Point coordinates;

            @Override
            public void mousePressed(MouseEvent e){
                dragging = true;
                Point mouse = e.getLocationOnScreen();
                coordinates = new Point(mouse);
            }

            @Override
            public void mouseDragged(MouseEvent e){
                frame.setLocation(e.getXOnScreen() - coordinates.x, e.getYOnScreen() - coordinates.y);
            }

            public void mouseReleased(MouseEvent e){
                dragging = false;
                frame.setLocation(e.getXOnScreen() - coordinates.x, e.getYOnScreen() - coordinates.y);
                System.out.println("works");
            }
        };
    }
}

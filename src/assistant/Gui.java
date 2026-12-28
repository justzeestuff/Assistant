package src.assistant;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.Toolkit;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import javax.swing.JFrame;

public class Gui {

    static JFrame frame;

    public static void main(String[] args) {
        window();
        movement();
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

    public static Point randomCoordinate() {
        Random random = ThreadLocalRandom.current();
        Dimension size = Toolkit.getDefaultToolkit().getScreenSize();

        int x = random.nextInt(0, size.width - frame.getWidth());
        int y = random.nextInt(0, size.height - frame.getHeight());

        return new Point(x, y);
    }

    public static void movement() {
        while (true) {
            try {
                Thread.sleep(ThreadLocalRandom.current().nextInt(2000, 8000));

                // Avoid Center
                Point screenCenter = new Point(
                        Toolkit.getDefaultToolkit().getScreenSize().width / 2,
                        Toolkit.getDefaultToolkit().getScreenSize().height / 2
                );

                // random location
                Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();

                Point destination = new Point();
                do {
                    // Random Position
                    destination.x = ThreadLocalRandom.current().nextInt(0, screen.width - frame.getWidth() + 1);
                    destination.y = ThreadLocalRandom.current().nextInt(0, screen.height - frame.getHeight() + 1);
                }
                // Avoid Center for Fps games 
                while (destination.x >= screenCenter.x - frame.getWidth()
                        && destination.x <= screenCenter.x + frame.getWidth()
                        && destination.y >= screenCenter.y - frame.getHeight()
                        && destination.y <= screenCenter.y + frame.getHeight());

                Point coordinates = frame.getLocation();
                while (coordinates.x != destination.x || coordinates.y != destination.y) {
                    // Set coordinates
                    coordinates.x += Integer.compare(destination.x, coordinates.x);
                    coordinates.y += Integer.compare(destination.y, coordinates.y);
                    frame.setLocation(coordinates);

                    // Smooth movement
                    Thread.sleep(10);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        }
    }
}

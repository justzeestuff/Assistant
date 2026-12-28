package src.assistant;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.Toolkit;
import java.util.concurrent.ThreadLocalRandom;
import javax.swing.JFrame;

public class Behaviour {
    static int energy = 100;
    static boolean tierd = false;

    public static void main(JFrame frame) {
        movement(frame);
    }

    public static void movement(JFrame frame) {
        if (!tierd) {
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
                    } // Avoid Center for Fps games 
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

                    // Reduce energy with each move
                    energy -= 5;
                    if(energy == 0){
                        tierd = true;
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

            }
        }
        else{
            while(true){
                try {
                    Thread.sleep(10,000);
                    energy += 5;
                    if(energy == 100) {
                        tierd = false;
                    }
                } 
                catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}

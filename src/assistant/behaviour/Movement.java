package src.assistant.behaviour;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.Toolkit;
import java.util.concurrent.ThreadLocalRandom;
import javax.swing.JFrame;

public class Movement {

    static int energy = 100;
    static int energySteps = 5;
    static boolean tierd = false;

    public static void main(JFrame frame) {
        movement(frame);
    }

    public static Point RandomCoordiante(JFrame frame) {
        Point screenCenter = new Point(
                Toolkit.getDefaultToolkit().getScreenSize().width / 2,
                Toolkit.getDefaultToolkit().getScreenSize().height / 2
        );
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

        return destination;
    }

    public static void movement(JFrame frame) {
        while (!tierd) {
            try {
                Thread.sleep(ThreadLocalRandom.current().nextInt(2000, 8000));

                Point destination = RandomCoordiante(frame);
                Point coordinates = frame.getLocation();
                
                while (coordinates.x != destination.x || coordinates.y != destination.y) {
                    coordinates.x += Integer.compare(destination.x, coordinates.x);
                    coordinates.y += Integer.compare(destination.y, coordinates.y);
                    frame.setLocation(coordinates);
                    Thread.sleep(10);
                }

                energy -= energySteps;
                if (energy == 0) {
                    tierd = true;
                    noEnergy(frame);
                }

                System.out.println(energy);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void noEnergy(JFrame frame){
        while (tierd) {
            try {
                Thread.sleep(10000);
                if (energy < 100) {
                    energy += energySteps; 
                }
                else {
                    tierd = false;
                    movement(frame);
                }

                System.out.println(energy);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

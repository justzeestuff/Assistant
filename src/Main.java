package src;
import javax.swing.JFrame;
import src.assistant.*;
import src.assistant.behaviour.Movement;

public class Main{
    public static void main(){
        Gui window = new Gui();
        Movement behaviour = new Movement();

        JFrame frame = Gui.main();
        Movement.main(frame);
    }
}   
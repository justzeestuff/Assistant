package src;
import javax.swing.JFrame;
import src.assistant.*;

public class Main{
    public static void main(){
        Gui window = new Gui();
        Behaviour behaviour = new Behaviour();

        JFrame frame = Gui.main();
        Behaviour.main(frame);
    }
}

import java.util.Scanner;

public class MainProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BookRegister register = new BookRegister();

        UserInterface ui = new UserInterface(scanner, register);
        ui.start();
    }

}


import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class RecipeSearch {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RecipeRegister register = new RecipeRegister();
        UserInterface ui = new UserInterface(scanner, register);
        //System.out.println(System.getProperty("user.dir"));
        ui.start();

    }

}


import java.util.Scanner;

public class AreWeThereYet {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while(true){
            System.out.println("Give a number:");
            int user = Integer.parseInt(scanner.nextLine());
            if (user==4){
                break;
            }
        }
    }
}

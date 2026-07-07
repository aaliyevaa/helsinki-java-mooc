
import java.util.Scanner;

public class NumberOfNegativeNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = 0;
        while (true) {
            System.out.println("Give a number:");
            int user = Integer.parseInt(scanner.nextLine());
            if (user == 0){
                break;
            } else if (user <0) {
                count++;
            }
        }
        System.out.println("Number of negative numbers: "+count);

    }
}


import java.util.Scanner;

public class NumberOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = 0;
        int sum = 0;

        while (true){
            System.out.println("Give a number:");
            int user = Integer.parseInt(scanner.nextLine());
            if (user == 0) {
                break;
            } else {
                count++;
                sum+=user;
            }
        }

        System.out.println("Number of numbers: "+count);
        System.out.println("Sum of the numbers: "+sum);
    }
}

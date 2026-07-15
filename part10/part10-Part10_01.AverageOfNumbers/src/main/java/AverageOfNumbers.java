
import java.util.ArrayList;
import java.util.Scanner;

public class AverageOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Write your program here

        ArrayList<String> list = new ArrayList<>();


        System.out.println("Input numbers, type \"end\" to stop.\n");
        while(true){
            String user = scanner.nextLine();
            if (user.equals("end")){
                break;
            }

            list.add(user);
        }

        double avrg = list.stream()
                .mapToInt(s -> Integer.parseInt(s))
                .average()
                .getAsDouble();

        System.out.println("average of the numbers: "+avrg);

    }
}

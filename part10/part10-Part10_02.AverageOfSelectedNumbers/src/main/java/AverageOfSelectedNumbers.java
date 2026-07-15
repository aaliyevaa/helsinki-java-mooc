
import java.util.ArrayList;
import java.util.Scanner;

public class AverageOfSelectedNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // toteuta ohjelmasi tänne

        ArrayList<String> list = new ArrayList<>();

        while(true){
            System.out.println("Input numbers, type \"end\" to stop.");
            String user = scanner.nextLine();
            if(user.equals("end")){
                break;
            }

            list.add(user);
        }

        System.out.println("Print the average of the negative numbers or the positive numbers? (n/p)");
        String choice = scanner.nextLine();
        if(choice.equals("n")){
            double navrg = list.stream()
                    .mapToInt(s -> Integer.parseInt(s))
                    .filter(n -> n <0)
                    .average()
                    .getAsDouble();
            System.out.println("Average of the negative numbers: "+navrg);
        } else{
            double pavrg = list.stream()
                    .mapToInt(s -> Integer.parseInt(s))
                    .filter(n -> n>=0)
                    .average()
                    .getAsDouble();

            System.out.println("Average of the positive numbers: "+pavrg);
        }

    }
}

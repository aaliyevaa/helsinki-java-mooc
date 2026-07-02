
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OnlyTheseNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();
        while (true) {
            int number = Integer.valueOf(scanner.nextLine());
            if (number == -1) {
                System.out.println("From where?");
                int from = Integer.parseInt(scanner.nextLine());
                System.out.println("To where?");
                int to = Integer.parseInt(scanner.nextLine());
                List<Integer> slice = numbers.subList(from, to+1);
                for(int i:slice){
                    System.out.println(i);
                }
                break;
            }

            numbers.add(number);
        }

    }
}


import java.util.ArrayList;
import java.util.Scanner;

public class LimitedNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();

        while (true){
            int user = Integer.parseInt(scanner.nextLine());
            if(user<0){
                break;
            }
            list.add(user);
        }

        list.stream()
                .filter(n -> n<=5 && n>=1)
                .forEach(System.out::println);

    }
}

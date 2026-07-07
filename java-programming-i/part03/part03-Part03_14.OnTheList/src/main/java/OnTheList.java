
import java.util.ArrayList;
import java.util.Scanner;

public class OnTheList {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> list = new ArrayList<>();
        while (true) {
            String input = scanner.nextLine();
            if (input.equals("")) {
                break;
            }

            list.add(input);
        }

        System.out.println("Search for?");
        String target = scanner.nextLine();
        if(list.contains(target)){
            System.out.printf("%s was found!", target);
        } else {
            System.out.printf("%s was not found!", target);
        }

    }
}

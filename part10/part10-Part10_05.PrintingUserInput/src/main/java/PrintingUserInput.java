
import java.util.ArrayList;
import java.util.Scanner;

public class PrintingUserInput {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> list = new ArrayList<>();

        while(true){
            String user = scanner.nextLine();
            if(user.isEmpty()){
                break;
            }

            list.add(user);
        }

        String output = list.stream()
                .reduce("", (prev, word) -> prev + word);
        System.out.println(output);
    }
}

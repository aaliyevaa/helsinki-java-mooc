
import java.util.Scanner;

public class FirstWords {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while(true){
            String inp = scanner.nextLine();
            if(inp.isEmpty()){
                break;
            }
            String[] words = inp.split(" ");
            System.out.println(words[0]);
        }

    }
}

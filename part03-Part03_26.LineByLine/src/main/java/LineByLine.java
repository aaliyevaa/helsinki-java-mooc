
import java.util.Scanner;

public class LineByLine {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while(true){
           String inp = scanner.nextLine();
            if (inp.isEmpty()){
                break;
            }

            String[] words = inp.split(" ");
            for(String word: words){
                if (!word.equals(" ")){
                    System.out.println(word);
                }
            }
        }

    }
}

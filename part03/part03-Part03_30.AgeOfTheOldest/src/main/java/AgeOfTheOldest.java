
import java.util.ArrayList;
import java.util.Scanner;

public class AgeOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> ages = new ArrayList<>();
        while(true){
            String users = scanner.nextLine();
            if(users.isEmpty()){
                break;
            }
            String[] data = users.split(",");
            ages.add(Integer.parseInt(data[1]));

        }
        int oldest = ages.get(0);
        for(int age: ages){
            if(age>oldest){
                oldest = age;
            }
        }
        System.out.println("Age of the oldest: "+oldest);

    }
}

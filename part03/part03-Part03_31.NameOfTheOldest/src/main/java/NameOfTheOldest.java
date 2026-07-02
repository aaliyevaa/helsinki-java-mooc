
import java.util.ArrayList;
import java.util.Scanner;

public class NameOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> ages = new ArrayList<>();
        ArrayList<String> names = new ArrayList<>();
        while(true){
            String users = scanner.nextLine();
            if(users.isEmpty()){
                break;
            }
            String[] data = users.split(",");
            names.add(data[0]);
            ages.add(Integer.parseInt(data[1]));

        }
        int oldest = ages.get(0);
        int index = 0;
        for(int age: ages){
            if(age>oldest){
                oldest = age;
                index = ages.indexOf(oldest);
            }
        }
        System.out.println("Name of the oldest: "+names.get(index));

    }
}

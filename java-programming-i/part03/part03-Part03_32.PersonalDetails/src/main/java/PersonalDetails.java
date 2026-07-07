
import javax.sound.midi.Soundbank;
import java.util.ArrayList;
import java.util.Scanner;

public class PersonalDetails {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> years = new ArrayList<>();
        ArrayList<String> names = new ArrayList<>();
        while(true){
            String users = scanner.nextLine();
            if(users.isEmpty()){
                break;
            }
            String[] data = users.split(",");
            years.add(Integer.parseInt(data[1]));
            names.add(data[0]);
        }
        String longest = names.get(0);
        int index = 0;
        for (String name: names){
            if(longest.length()<name.length()){
                index = names.indexOf(name);
                longest = name;
            }
        }
        System.out.println("Longest name: "+longest);

        int sum = 0;
        for (int year: years){
            sum+=year;
        }

        System.out.println("Average of the birth years: "+(double)sum/years.size());


    }
}

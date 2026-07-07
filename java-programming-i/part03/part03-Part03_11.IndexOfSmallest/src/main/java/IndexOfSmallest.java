
import java.util.ArrayList;
import java.util.Scanner;

public class IndexOfSmallest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();
        while(true){
            int n = Integer.parseInt(scanner.nextLine());
            if(n==9999){
                break;
            } else{
                list.add(n);
            }
        }

        int smallest = list.get(0);
        for(int num: list){
            if(num<smallest){
                smallest=num;
            }
        }

        System.out.println("Smallest number: "+smallest);
        for(int i: list){
            if(i==smallest){
                System.out.println("Found at index: "+list.indexOf(i));
            }
        }

        
    }
}

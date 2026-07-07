
import java.nio.file.Paths;
import java.util.Scanner;

public class IsItInTheFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Name of the file:");
        String file = scanner.nextLine();

        System.out.println("Search for:");
        String searchedFor = scanner.nextLine();
        boolean found = false;
        try(Scanner reader = new Scanner(Paths.get(file))){
            while(reader.hasNextLine()){
                String row = reader.nextLine();
                if (row.equals(searchedFor)){
                    found = true;
                    System.out.println("Found!");
                    break;
                } else {
                    found = false;
                }
            }
            if (!found){
                System.out.println("Not found");
            }
        } catch (Exception e) {
            System.out.println("Reading the file "+ file + " failed.");;
        }

    }
}

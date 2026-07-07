
import java.nio.file.Paths;
import java.util.Scanner;

public class RecordsFromAFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Name of the file:");
        String file = scanner.nextLine();

        try(Scanner reader = new Scanner(Paths.get(file))){
            while (reader.hasNextLine()){
                String row = reader.nextLine();
                String[] data = row.split(",");
                System.out.println(data[0]+", age: "+data[1]+" years");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}

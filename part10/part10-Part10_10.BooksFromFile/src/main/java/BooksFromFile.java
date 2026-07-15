
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class BooksFromFile {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // test your method here

    }

    public static List<Book> readBooks(String file){
        ArrayList<Book> books = new ArrayList<>();

        try{
            Files.lines(Paths.get(file))
                    .map(row -> row.split(","))
                    .filter(data -> data.length>=4)
                    .map(data -> new Book(data[0], Integer.parseInt(data[1]), Integer.parseInt(data[2]), data[3]))
                    .forEach(book -> books.add(book));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return books;
    }

}

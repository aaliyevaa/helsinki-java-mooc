import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class BookRegister {
    private ArrayList<Book> books;

    public BookRegister(){
        this.books = new ArrayList<>();
    }

    public void add (Book book){
        this.books.add(book);
    }

    public void print(){
        System.out.println(this.books.size()+ " books in total.");
        System.out.println("Books:");
        Comparator<Book> comparator = Comparator
                .comparing(Book::getAge)
                .thenComparing(Book::getName);
        Collections.sort(books, comparator);
        books.stream()
                .forEach(book -> System.out.println(book));
    }
}

public class Book implements Packable{
    private String author;
    private String name;
    private double bookWeight;

    public Book(String author, String name, double bookWeight){
        this.author = author;
        this.name = name;
        this.bookWeight = bookWeight;
    }

    @Override
    public double weight() {
        return this.bookWeight;
    }

    @Override
    public String toString(){
        return String.format("%s: %s", this.author, this.name);
    }
}


public class Book {

    private String name;
    private int publicationYear;

    public Book(String name, int publicationYear) {
        this.name = name;
        this.publicationYear = publicationYear;
    }

    public String getName() {
        return name;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    @Override
    public boolean equals(Object obj){
        if (obj == this) {return true;}

        if (!(obj instanceof Book)) {return false;}

        Book compared = (Book) obj;

        return (this.name.equals(((compared.name))) &&
                this.publicationYear == compared.publicationYear);
    }

}

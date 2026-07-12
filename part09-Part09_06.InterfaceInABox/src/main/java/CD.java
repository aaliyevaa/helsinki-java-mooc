public class CD implements Packable{
    private String artist;
    private String name;
    private int year;
    private double CDWeight;

    public CD(String artist, String name, int year){
        this.artist = artist;
        this.name = name;
        this.year = year;
        this.CDWeight = 0.1;
    }

    @Override
    public double weight() {
        return CDWeight;
    }

    @Override
    public String toString() {
        return String.format("%s: %s (%d)", this.artist, this.name, this.year);
    }
}

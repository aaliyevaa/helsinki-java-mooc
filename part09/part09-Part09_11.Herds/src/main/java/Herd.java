
import java.util.ArrayList;

public class Herd implements Movable{
    private ArrayList<Movable> organisms;

    public Herd(){
        this.organisms = new ArrayList<>();
    }

    public String toString() {
        String newString = "";
        for (Movable mov : organisms) {
            newString += mov.toString().trim() + "\n";
        }
        return newString;
    }

    public void move(int dx, int dy){
        for(Movable org: organisms){
            org.move(dx, dy);
        }
    }

    public void addToHerd(Movable movable){
        organisms.add(movable);
    }
}

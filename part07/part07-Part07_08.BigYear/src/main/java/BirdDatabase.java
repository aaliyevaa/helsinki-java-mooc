import java.util.ArrayList;

public class BirdDatabase {
    private ArrayList<Bird> birds;
    //private int counts;

    public BirdDatabase(){
        this.birds = new ArrayList<>();
       //this.counts = 0;
    }

   // public int getCounts() {return this.counts;}

    public void addBird(Bird bird){
        birds.add(bird);
    }

    public void addObservation(String name) {
        for (Bird bird: birds){
            if (bird.getName().equals(name)){
                bird.observe();
                return;
            }
        }
        System.out.println("Not a bird!");
    }

    public void printAll(){
        for (Bird bird: birds){
            System.out.println(bird);
        }
    }

    public void printOne(String name){
        for (Bird bird: birds){
            if (bird.getName().equals(name)){
                System.out.println(bird);
            }
        }
    }
}

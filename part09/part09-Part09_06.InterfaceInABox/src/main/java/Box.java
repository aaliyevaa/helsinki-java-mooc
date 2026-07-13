

import java.util.ArrayList;

public class Box implements Packable {
    private double max;
    private ArrayList<Packable> items;

    public Box(double max){
        this.max = max;
        this.items = new ArrayList<>();
    }

    @Override
    public double weight(){
        double sum = 0;
        for (Packable item: items){
            sum+=item.weight();
        }
        return sum;
    }

    public void add(Packable item){
        if (this.weight() + item.weight() <= max){
            this.items.add(item);
        }
    }

    @Override
    public String toString(){
        return String.format("Box: %d items, total weight %.1f kg", this.items.size(), this.weight());
    }

}

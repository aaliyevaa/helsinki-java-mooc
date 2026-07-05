import java.util.ArrayList;

public class Hold {
    private int maxWeight;
    private ArrayList<Suitcase> cases;

    public Hold(int maxWeight){
        this.maxWeight = maxWeight;
        cases = new ArrayList<>();
    }

    public int totalWeight(ArrayList<Suitcase> cases){
        int total = 0;
        for (Suitcase suit: cases){
            total += suit.totalWeight();
        }
        return total;
    }

    public void addSuitcase(Suitcase suitcase){
        if (!(suitcase.totalWeight() + this.totalWeight(cases) > maxWeight)){
            cases.add(suitcase);
        }
    }

    public void printItems() {
        for (Suitcase suit: cases){
            suit.printItems();
        }
    }

    @Override
    public String toString(){
        return String.format("%d suitcases (%d kg)", cases.size(), this.totalWeight(cases));
    }


}

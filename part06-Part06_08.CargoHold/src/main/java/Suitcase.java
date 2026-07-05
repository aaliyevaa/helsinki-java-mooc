import java.util.ArrayList;

public class Suitcase {
    private int maxWeight;
    private ArrayList<Item> items;

    public Suitcase(int maxWeight){
        this.maxWeight =maxWeight;
        items = new ArrayList<>();
    }

    public int totalWeight(){
        int tot = 0;
        for (Item i: this.items){
            tot += i.getWeight();
        }
        return tot;
    }
    public void addItem(Item item) {
        if (!(totalWeight()+ item.getWeight() > maxWeight)){
            items.add(item);
        }
    }

    public void printItems() {
        for (Item item: items){
            System.out.println(item);
        }
    }

    public Item heaviestItem() {
        if (items.isEmpty()){
            return null;
        }
        Item obj = items.get(0);

        for(Item item: items){
            if (item.getWeight() > obj.getWeight()){
                obj = item;
            }
        }
        return obj;
    }


    @Override
    public String toString(){
        if (items.isEmpty()) {
            return "no items (0 kg)";
        }

        if (items.size() == 1) {
            return String.format("%d item (%d kg)", items.size(), totalWeight());
        }
        return String.format("%d items (%d kg)", items.size(), totalWeight());
    }
}

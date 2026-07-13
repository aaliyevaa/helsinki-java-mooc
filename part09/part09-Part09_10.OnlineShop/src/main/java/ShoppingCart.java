import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
    private Map<String, Item> items;

    public ShoppingCart(){
        this.items = new HashMap<>();
    }

    public void add(String product, int price){
        if(items.keySet().contains(product)){
            items.get(product).increaseQuantity();
        } else {
            items.put(product, new Item(product, 1, price));
        }
    }

    public int price(){
        int sum = 0;
        for(Item item: items.values()){
            sum += item.price();
        }
        return sum;
    }

    public void print(){
        for(Item i: items.values()){
            System.out.println(i);
        }
    }

}

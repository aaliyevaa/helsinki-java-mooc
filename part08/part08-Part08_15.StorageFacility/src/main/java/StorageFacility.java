import java.util.ArrayList;
import java.util.HashMap;

public class StorageFacility {
    private HashMap<String, ArrayList<String>> data;

    public StorageFacility() {
        this.data = new HashMap<>();
    }

    public void add(String unit, String item){
        this.data.putIfAbsent(unit, new ArrayList<>());
        this.data.get(unit).add(item);
    }

    public ArrayList<String> contents(String storageUnit){
        return this.data.getOrDefault(storageUnit, new ArrayList<>());
    }

    public void remove(String storageUnit, String item){
        this.data.get(storageUnit).remove(item);
        if (this.data.get(storageUnit).isEmpty()){
            this.data.remove(storageUnit);
        }
    }

    public ArrayList<String> storageUnits(){
        ArrayList<String> units = new ArrayList<>(this.data.keySet());
        return units;
    }
}

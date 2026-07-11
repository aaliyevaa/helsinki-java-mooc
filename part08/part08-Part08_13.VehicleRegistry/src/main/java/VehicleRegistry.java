import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class VehicleRegistry {

    private HashMap<LicensePlate,String> data;

    public VehicleRegistry(){
        this.data = new HashMap<>();
    }

    public boolean add(LicensePlate licensePlate, String owner){
        if(!data.containsKey(licensePlate)){
            data.put(licensePlate, owner);
            return true;
        }
        return false;
    }

    public String get(LicensePlate licensePlate){
        return data.get(licensePlate);
    }

    public boolean remove(LicensePlate licensePlate){
        if(!data.containsKey(licensePlate)){
            return false;
        }
        data.remove(licensePlate);
        return true;
    }

    public void printLicensePlates(){
        for(LicensePlate plate: data.keySet()){
            System.out.println(plate);
        }
    }

    public void printOwners(){
        Set<String> valueSet = new HashSet<>(data.values());
        for(String owner: valueSet){
            System.out.println(owner);
        }

    }
}

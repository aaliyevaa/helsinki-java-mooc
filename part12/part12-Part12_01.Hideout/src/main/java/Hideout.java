import java.util.ArrayList;

public class Hideout<T>{
    private ArrayList<T> values;

    public Hideout(){
        this.values = new ArrayList<>();
    }

    public void putIntoHideout(T toHide){
        if(!values.contains(toHide)){
            values.add(toHide);
        } else{
            values.clear();
        }
    }

    public T takeFromHideout(){
        if(values.isEmpty()){
            return null;
        }
        T val = values.get(0);
        values.remove(val);
        return val;
    }

    public boolean isInHideout(){
        return !values.isEmpty();

    }}

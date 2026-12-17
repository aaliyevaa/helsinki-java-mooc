import java.util.ArrayList;

public class Pipe<T>{
    private ArrayList<T> list;

    public Pipe(){
        this.list = new ArrayList<>();
    }

    public void putIntoPipe(T value){
        list.add(value);
    }

    public T takeFromPipe(){
        if (list.isEmpty()){
            return null;
        }

        T value = list.get(0);
        list.remove(value);
        return value;
    }

    public boolean isInPipe(){
        return !list.isEmpty();
    }
}

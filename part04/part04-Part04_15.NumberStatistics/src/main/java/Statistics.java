import java.lang.reflect.Array;
import java.util.ArrayList;

public class Statistics {
    private int count;
    private int sum;

    //private ArrayList<Integer> list = new ArrayList<>();

    public Statistics() {
        this.count = 0;
    }

    public void addNumber(int number) {
        this.count++;
        //list.add(number);
        this.sum += number;
    }

    public int getCount() {
        return this.count;
    }

    public int sum() {
        if (this.count == 0) {
            return 0;
        }
        return this.sum;
    }

    public double average(){
        if(this.count ==0){
            return 0;
        }
        return (double) this.sum/this.count;

    }}


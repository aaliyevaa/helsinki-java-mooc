import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class Hand implements Comparable<Hand> {
    private ArrayList<Card> cards;

    public Hand(){
        this.cards = new ArrayList<>();
    }

    public void add(Card card){
        this.cards.add(card);
    }

    public void print(){
        for(Card card: this.cards){
            System.out.println(card);
        }
    }

    public void sort(){
        Collections.sort(this.cards);
    }

    public void sortBySuit(){
        Collections.sort(this.cards, new BySuitInValueOrder());
    }

    @Override
    public int compareTo(Hand other){
        int thisHand = this.cards.stream()
                .map(card -> card.getValue())
                .reduce(0, (a,b)->a+b);

        int otherHand =  other.cards.stream()
                .map(card -> card.getValue())
                .reduce(0, (a,b)->a+b);

        return thisHand-otherHand;
    }


}

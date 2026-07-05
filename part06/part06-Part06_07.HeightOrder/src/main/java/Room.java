import java.util.ArrayList;

public class Room {
    private ArrayList<Person> persons;

    public Room() {
        persons = new ArrayList<>();
    }

    public void add(Person person){
        persons.add(person);
    }

    public boolean isEmpty() {
        return persons.isEmpty();
    }

    public ArrayList<Person> getPersons(){
        return persons;
    }

    public Person shortest(){
        if (persons.isEmpty()) {
            return null;
        }

        Person obj = persons.get(0);

        for(Person per: persons){
            if (per.getHeight() < obj.getHeight()){
                obj = per;
            }
        }
        return obj;
    }

    public Person take() {
        if (persons.isEmpty()){
            return null;
        }
        int index = persons.indexOf(this.shortest());
        Person taken = persons.remove(index);
        return taken;

    }
}

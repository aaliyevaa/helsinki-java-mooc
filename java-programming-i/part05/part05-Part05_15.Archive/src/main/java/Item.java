public class Item {
    private String identifier;
    private String name;

    public Item(String indentifier, String name){
        this.identifier = indentifier;
        this.name = name;
    }

    @Override
    public String toString(){
        return String.format("%s: %s", this.identifier, this.name);
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj) {return true;}

        if (!(obj instanceof Item)) {return false;}

        Item compared = (Item) obj;

        return this.identifier.equals(compared.identifier);
    }

}

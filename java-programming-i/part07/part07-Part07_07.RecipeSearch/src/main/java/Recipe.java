import java.util.ArrayList;

public class Recipe {
    private String name;
    private int cookingTime;
    private ArrayList<String> ingredients;

    public Recipe(String name, int cookingTime){
        this.name = name;
        this.cookingTime = cookingTime;
        this.ingredients = new ArrayList<>();
    }

    public String getName() {return this.name;}
    public int getCookingTime() {return this.cookingTime;}

    public ArrayList<String> getIngredients(){
        return ingredients;
    }

    public void addIngredients(String ing) {
        ingredients.add(ing);
    }

    @Override
    public String toString(){
        return String.format("%s, cooking time: %d", this.name, this.cookingTime);
    }
}

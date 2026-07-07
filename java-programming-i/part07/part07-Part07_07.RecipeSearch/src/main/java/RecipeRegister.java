import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class RecipeRegister {
    private Scanner scanner;
    private ArrayList<Recipe> recipes;

    public RecipeRegister(){

        this.recipes = new ArrayList<>();
    }

    public void addRecipes(String file) throws IOException{
        this.scanner = new Scanner(Paths.get(file));
        while(scanner.hasNextLine()){
            String name = scanner.nextLine();
            if(name.isEmpty()){
                continue;
            }
            int cookingTime = Integer.parseInt(scanner.nextLine());
            Recipe recipe = new Recipe(name, cookingTime);

            while(scanner.hasNextLine()){
                String line = scanner.nextLine();
                if (line.isEmpty()){
                    recipes.add(recipe);
                    break;
                }
                recipe.addIngredients(line);
            }
            recipes.add(recipe);
        }
        scanner.close();
    }

    public void printRecipes(){
        for (Recipe recipe: recipes){
            System.out.println(recipe);
        }
    }

    public void findRecipe(String searched){
        for (Recipe recipe: recipes){
            if (recipe.getName().contains(searched)){
                System.out.println(recipe);
            }
        }
    }

    public void findIngredient(String ing){
        for (Recipe recipe: recipes){
            if(recipe.getIngredients().contains(ing)){
                System.out.println(recipe);
            }
        }
    }

    public void findCookingTime(int time){
        for (Recipe recipe: recipes){
            if (recipe.getCookingTime() <= time){
                System.out.println(recipe);
            }
        }
    }

}

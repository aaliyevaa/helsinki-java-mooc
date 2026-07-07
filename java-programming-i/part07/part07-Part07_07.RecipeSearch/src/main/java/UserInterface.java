
import java.util.Scanner;

public class UserInterface {
    private Scanner scanner;
    private RecipeRegister register;

    public UserInterface(Scanner scanner, RecipeRegister register){
        this.scanner = scanner;
        this.register = register;
    }

    public void start(){
        System.out.println("File to read:");
        String file = scanner.nextLine();
        try{
            this.register.addRecipes(file);
            System.out.println("Commands:\nlist - lists the recipes\nstop - stops the program");
            System.out.println("find name - searches recipes by name");
            System.out.println("find cooking time - searches recipes by cooking time");
            System.out.println("find ingredient - searches recipes by ingredient");

            while (true) {
                System.out.println("Enter command:");
                String command = scanner.nextLine();
                System.out.println(" ");

                switch(command){
                    case "stop":
                        this.scanner.close();
                        return;

                    case "list":
                        System.out.println("Recipes:");
                        register.printRecipes();
                        break;

                    case "find name":
                        System.out.println("Searched word:");
                        String searched = scanner.nextLine();
                        System.out.println("Recipes:");
                        register.findRecipe(searched);
                        break;

                    case "find ingredient":
                        System.out.println("Ingredient:");
                        String ing = scanner.nextLine();
                        register.findIngredient(ing);
                        break;

                    case "find cooking time":
                        System.out.println("Max cooking time:");
                        int time = Integer.parseInt(scanner.nextLine());
                        System.out.println("Recipes:");
                        register.findCookingTime(time);
                        break;
                }

            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

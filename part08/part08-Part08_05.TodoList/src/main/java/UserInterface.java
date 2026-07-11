import java.util.Scanner;

public class UserInterface {
    private Scanner scanner;
    private TodoList list;

    public UserInterface(TodoList list, Scanner scanner){
        this.list = list;
        this.scanner =scanner;
    }

    public void start(){
        while(true){
            System.out.println("Command: ");
            String cmd = scanner.nextLine();

            switch(cmd){
                case "stop":
                    return;

                case "add":
                    System.out.println("To add:");
                    String newTask = scanner.nextLine();
                    list.add(newTask);
                    break;

                case "list":
                    list.print();
                    break;

                case "remove":
                    System.out.println("Which one is removed? ");
                    int id = Integer.parseInt(scanner.nextLine());
                    list.remove(id);
                    break;
            }
        }
    }

}

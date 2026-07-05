import java.util.Scanner;

public class UserInterface {
    private Scanner scanner;
    private TodoList list;

    public UserInterface(TodoList list, Scanner scanner){
        this.scanner = scanner;
        this.list = list;
    }

    public void start(){
        while (true){
            System.out.println("Command:");
            String command = scanner.nextLine();
            switch (command) {
                case "stop":
                    return;

                case "add":
                    System.out.println("To add:");
                    String task = scanner.nextLine();
                    list.add(task);
                    break;

                case "list":
                    list.print();
                    break;

                case "remove":
                    System.out.println("Which one is removed?");
                    String id = scanner.nextLine();
                    list.remove(Integer.parseInt(id));
                    break;
            }
        }
    }
}

import java.util.Scanner;

public class UserInterface {
    private Scanner scanner;
    private BirdDatabase db;

    public UserInterface(Scanner scanner, BirdDatabase db){
        this.scanner = scanner;
        this.db = db;
    }

    public void start(){
        while(true){
            System.out.println("?:");
            String command = scanner.nextLine();

            switch (command){
                case "Quit":
                    scanner.close();
                    return;

                case "Add":
                    System.out.println("Name:");
                    String name = scanner.nextLine();
                    System.out.println("Name in Latin:");
                    String latinName = scanner.nextLine();
                    db.addBird(new Bird(name, latinName));
                    break;

                case "Observation":
                    System.out.println("Bird?:");
                    String nameObserved = scanner.nextLine();
                    db.addObservation(nameObserved);
                    break;

                case "All":
                    db.printAll();
                    break;

                case "One":
                    System.out.println("Bird?:");
                    String nameOne = scanner.nextLine();
                    db.printOne(nameOne);
                    break;
            }

        }
    }
}

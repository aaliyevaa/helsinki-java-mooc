import java.util.Scanner;

public class UserInterface {
    private Scanner scanner;
    private BookRegister register;

    public UserInterface(Scanner scanner, BookRegister register){
        this.scanner = scanner;
        this.register = register;
    }

    public void start() {
        while(true){
            System.out.println("Input the name of the book, empty stops:");
            String name = scanner.nextLine();
            if(name.isEmpty()){
                register.print();
                return;
            }
            System.out.println("Input the age recommendation: ");
            int age = Integer.parseInt(scanner.nextLine());
            register.add(new Book(name, age));
        }
    }


}

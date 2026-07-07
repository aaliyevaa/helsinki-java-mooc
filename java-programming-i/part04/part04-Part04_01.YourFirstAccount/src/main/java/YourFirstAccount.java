
public class YourFirstAccount {

    public static void main(String[] args) {
        Account myAccount = new Account("Account1", 100);
        myAccount.deposit(20);
        System.out.println(myAccount);
    }
}

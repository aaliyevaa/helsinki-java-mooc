
public class YourFirstBankTransfer {

    public static void main(String[] args) {
        Account mattew = new Account("Matthews account", 1000);
        Account myAcc = new Account("My account", 0);
        mattew.withdrawal(100);
        myAcc.deposit(100);
        System.out.println(mattew);
        System.out.println(myAcc);
    }
}

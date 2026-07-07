public class Debt {
    private double balance;
    private double interestRate;

    public Debt(double initialBalance,double initialIntresetRate){
        this.balance = initialBalance;
        this.interestRate = initialIntresetRate;
    }

    public void printBalance() {
        System.out.println(this.balance);
    }

    public void waitOneYear(){
        this.balance*=this.interestRate;
    }
}

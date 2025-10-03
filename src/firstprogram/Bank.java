package firstprogram;
abstract class Account {
    protected double balance;
    public double chargeRate;
    public double loanRate;

    void deposit(double amount){
        this.balance += amount;
    }

    abstract void withdraw(double amount);

    double getBalance(){
        return this.balance;
    }
}

class SavingAccount extends Account{
    public double minBalance = 2/100;
    SavingAccount(double balance) {
        this.balance = balance;
    }
    void yearlyCharge(){
        System.out.println("Yearly charge 5%");
        double charge = this.balance * 5 / 100;
        this.balance = this.balance - charge;
    }

    void loan(){
        double loanAmount = this.balance * 50 / 100;
        this.balance = this.balance + loanAmount;
        System.out.println("Loan Given: " + loanAmount);
    }

    void withdraw(double amount){
        double afterWithdrawBalance = this.balance - amount; // 0
        double check = (this.balance * ( this.minBalance));

        // System.out.println(check);
        if(check <= afterWithdrawBalance){
            this.balance -= amount;
            System.out.println("Success");
        } else{
            System.out.println("Balance not Enough");
        }
    }
}

public class Bank
{
    public static void main(String[] args) {
        SavingAccount sv = new SavingAccount(100);
        System.out.println("Curr. Balance:  " + sv.getBalance());
        sv.yearlyCharge();
        System.out.println("Curr. Balance:  " + sv.getBalance());
        sv.loan();
        System.out.println("Curr. Balance:  " + sv.getBalance());
        sv.withdraw(100);
        System.out.println("Curr. Balance:  " + sv.getBalance());
        sv.withdraw(20);
        System.out.println("Curr. Balance:  " + sv.getBalance());
    }
}
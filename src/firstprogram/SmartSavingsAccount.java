package firstprogram;
import java.util.ArrayList;
import java.util.Date;
import java.text.SimpleDateFormat;

public class SmartSavingsAccount {
    private double balance;
    private ArrayList<Deposit> deposits;

    public SmartSavingsAccount() {
        this.balance = 0.0;
        this.deposits = new ArrayList<>();
    }

    public void deposit(double amount, String note) {
        balance += amount;
        deposits.add(new Deposit(amount, note == null ? "" : note));
        System.out.println("Deposit of " + amount + " BDT processed. " + (note == null || note.isEmpty() ? "" : "Note: " + note));
    }

    public void deposit(double amount) {
        deposit(amount, "");
    }

    public double getBalance() {
        return balance;
    }


    public void printDepositHistory() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for (Deposit deposit : deposits) {
            System.out.println("Amount: " + deposit.getAmount() + " BDT, Date: " + sdf.format(deposit.getDate()) + ", Note: " + deposit.getNote());
        }
    }

    private class Deposit {
        private double amount;
        private String note;
        private Date date;

        public Deposit(double amount, String note) {
            this.amount = amount;
            this.note = note == null ? "" : note;
            this.date = new Date(); // Current date
        }

        public double getAmount() {
            return amount;
        }

        public String getNote() {
            return note;
        }

        public Date getDate() {
            return date;
        }
    }

    public static void main(String[] args) {
        // Create a new smart savings account
        SmartSavingsAccount account = new SmartSavingsAccount();

        // Simple deposit
        account.deposit(50000);

        // Deposit with a note
        account.deposit(25000, "Performance bonus");

        // Deposit with a note
        account.deposit(1300, "Birthday gift from Aunt Lucy on 2024-09-10");

        // Print account balance
        System.out.println("Account Balance: " + account.getBalance() + " BDT");

        // Print deposit history
        System.out.println("\nDeposit History:");
        account.printDepositHistory();
    }
}

public class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;

    public static final double MIN_BALANCE = 50000;
    public static final double TRANSFER_FEE_RATE = 0.02;

    public BankAccount(String accountNumber, String ownerName, double balance) {
        if (accountNumber == null || ownerName.isEmpty() || balance < MIN_BALANCE) {
            throw new IllegalArgumentException("Invalid account data");
        }
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit failed");
            return;
        }
        balance += amount;
        System.out.println("Deposit success");
    }

    public void withdraw(double amount) {
        if (amount <= 0 || balance - amount < MIN_BALANCE) {
            System.out.println("Withdraw failed");
            return;
        }
        balance -= amount;
        System.out.println("Withdraw success");
    }

    public void transfer(BankAccount receiver, double amount) {
        double fee = amount * TRANSFER_FEE_RATE;

        if (amount <= 0 || balance - amount - fee < MIN_BALANCE) {
            System.out.println("Transfer failed");
            return;
        }

        this.balance -= (amount + fee);
        receiver.balance += amount;

        System.out.println("Transfer success (fee: " + fee + ")");
    }
    public void payBill(String billName, double amount) {
        if (amount <= 0 || balance - amount < MIN_BALANCE) {
            System.out.println("Pay bill failed");
            return;
        }
        balance -= amount;
        System.out.println("Paid " + billName);
    }
    public double getBalance() {
        return balance;
    }
}
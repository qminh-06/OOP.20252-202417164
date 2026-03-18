public class Main {
    public static void main(String[] args) {

        BankAccount a = new BankAccount("001", "Minh", 100000);
        BankAccount b = new BankAccount("002", "An", 80000);

        // Deposit
        a.deposit(50000);
        a.deposit(-10); // fail

        // Withdraw
        a.withdraw(20000);
        a.withdraw(100000); // fail

        // Transfer
        a.transfer(b, 20000);
        a.transfer(b, 100000); // fail

        // Pay bill
        a.payBill("Electricity", 10000);

        // Final balance
        System.out.println("A balance: " + a.getBalance());
        System.out.println("B balance: " + b.getBalance());
    }
}
public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(String accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = 0.0;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + " | Balance: " + balance);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: " + amount + " | Balance: " + balance);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    public void transfer(BankAccount target, double amount) {
        if (amount > 0 && amount <= balance) {
            this.withdraw(amount);
            target.deposit(amount);
            System.out.println("Transferred " + amount + " to " + target.accountHolder);
        }
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        BankAccount alice = new BankAccount("ACC001", "Alice");
        BankAccount bob   = new BankAccount("ACC002", "Bob");

        alice.deposit(1000);
        alice.withdraw(200);
        alice.transfer(bob, 300);

        System.out.println("Alice balance: " + alice.getBalance());
        System.out.println("Bob balance:   " + bob.getBalance());
    }
}

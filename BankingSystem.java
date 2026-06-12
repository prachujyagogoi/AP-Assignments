import java.util.ArrayList;
import java.util.List;

class Account {
    private int accountNumber;
    private String ownerName;
    private double balance;

    public Account() {
        this(0, "Unknown", 0.0);
    }

    public Account(int accountNumber, String ownerName) {
        this(accountNumber, ownerName, 0.0);
    }

    public Account(int accountNumber, String ownerName, double balance) {
        if (accountNumber < 0) {
            throw new IllegalArgumentException("Account number cannot be negative.");
        }

        if (ownerName == null || ownerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Owner name cannot be empty.");
        }

        if (balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }

        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        if (accountNumber < 0) {
            throw new IllegalArgumentException("Account number cannot be negative.");
        }
        this.accountNumber = accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        if (ownerName == null || ownerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Owner name cannot be empty.");
        }
        this.ownerName = ownerName;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }

        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }

        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance.");
        }

        balance -= amount;
        System.out.println("Withdrawn: " + amount);
    }

    public void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(int accountNumber, String ownerName, double balance, double interestRate) {
        super(accountNumber, ownerName, balance);

        if (interestRate < 0) {
            throw new IllegalArgumentException("Interest rate cannot be negative.");
        }

        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        if (interestRate < 0) {
            throw new IllegalArgumentException("Interest rate cannot be negative.");
        }
        this.interestRate = interestRate;
    }

    public double calculateInterest() {
        return getBalance() * interestRate / 100;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Account Type: Savings Account");
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Interest Amount: " + calculateInterest());
        System.out.println("--------------------------------");
    }
}

class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(int accountNumber, String ownerName, double balance, double overdraftLimit) {
        super(accountNumber, ownerName, balance);

        if (overdraftLimit < 0) {
            throw new IllegalArgumentException("Overdraft limit cannot be negative.");
        }

        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit) {
        if (overdraftLimit < 0) {
            throw new IllegalArgumentException("Overdraft limit cannot be negative.");
        }
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }

        if (amount > getBalance() + overdraftLimit) {
            throw new IllegalArgumentException("Withdrawal exceeds overdraft limit.");
        }

        setBalance(getBalance() - amount);
        System.out.println("Withdrawn: " + amount);
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Account Type: Current Account");
        System.out.println("Overdraft Limit: " + overdraftLimit);
        System.out.println("--------------------------------");
    }
}

public class BankingSystem {
    public static void main(String[] args) {
        try {
            List<Account> accounts = new ArrayList<>();

            Account account1 = new SavingsAccount(101, "Rahul", 5000.0, 5.0);
            Account account2 = new CurrentAccount(102, "Priya", 3000.0, 2000.0);
            Account account3 = new SavingsAccount(103, "Amit", 7000.0, 4.5);

            accounts.add(account1);
            accounts.add(account2);
            accounts.add(account3);

            account1.deposit(1000);
            account1.withdraw(500);

            account2.withdraw(4500);

            System.out.println("\nBank Account Details:");
            System.out.println("--------------------------------");

            for (Account account : accounts) {
                account.display();
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
import java.util.ArrayList;
import java.util.List;

/** A skeleton of the banking-system class diagram (UML tutorial): fields private, one way to model it. */
class Bank {
    private final String code, address;
    private final List<Customer> customers = new ArrayList<>();
    private final List<Account> accounts = new ArrayList<>();
    private final List<ATM> atms = new ArrayList<>();
    Bank(String code, String address) { this.code = code; this.address = address; }
    void printAccounts() { for (Account a : accounts) System.out.println(a); }
    void add(Account a) { accounts.add(a); }
}

class Customer {
    private String name, address, dob, cardNumber; private int pin;
    private final List<Account> accounts = new ArrayList<>();             // 1 customer has 1..2 accounts
    boolean verifyPassword(int pin) { return this.pin == pin; }
}

abstract class Account {
    private final String number; protected double balance;
    Account(String number, double balance) { this.number = number; this.balance = balance; }
    void deposit(double amount) { balance += amount; }
    void withdraw(double amount) { if (amount > balance) throw new IllegalArgumentException("insufficient funds"); balance -= amount; }
    public String toString() { return getClass().getSimpleName() + " " + number + ": " + balance; }
}
class SavingsAccount extends Account { SavingsAccount(String n, double b) { super(n, b); } void addInterest(double rate) { balance += balance * rate; } }
class CheckingAccount extends Account { CheckingAccount(String n, double b) { super(n, b); } void issueCheque(double amount) { withdraw(amount); } }

class ATM {
    private String location, managedBy;
    ATMTransaction withdraw(Account a, double amount) { a.withdraw(amount); return new ATMTransaction("T1", "withdraw", amount, a); }
    double checkBalance(Account a) { return a.balance; }
}

class ATMTransaction {
    private final String id, type; private final double amount, balanceAfter;
    ATMTransaction(String id, String type, double amount, Account a) { this.id = id; this.type = type; this.amount = amount; this.balanceAfter = a.balance; }
    public String toString() { return id + " " + type + " " + amount + " -> balance " + balanceAfter; }
}

public class Banking {
    public static void main(String[] args) {
        Bank bank = new Bank("B1", "Delhi");
        Account s = new SavingsAccount("S-1", 1000), c = new CheckingAccount("C-1", 500);
        bank.add(s); bank.add(c);
        System.out.println(new ATM().withdraw(s, 200));
        bank.printAccounts();
    }
}

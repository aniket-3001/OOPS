import java.util.Scanner;

/** Tutorial: the Adapter pattern with CreditCard (target interface), BankDetails (adaptee) and BankCustomer (adapter). */
interface CreditCard {
    void giveBankDetails(Scanner sc);
    String getCreditCard();
}

class BankDetails {                                            // functionality exists, but not the interface the client wants
    private String bankName, accHolderName; private long accNumber;
    public String getBankName() { return bankName; }
    public void setBankName(String bankName) { this.bankName = bankName; }
    public String getAccHolderName() { return accHolderName; }
    public void setAccHolderName(String n) { this.accHolderName = n; }
    public long getAccNumber() { return accNumber; }
    public void setAccNumber(long accNumber) { this.accNumber = accNumber; }
}

class BankCustomer extends BankDetails implements CreditCard {  // class adapter: extends the adaptee, implements the target
    @Override public void giveBankDetails(Scanner sc) {
        System.out.print("Enter the account holder name :"); setAccHolderName(sc.nextLine());
        System.out.print("Enter the bank name :"); setBankName(sc.nextLine());
        System.out.print("Enter the account number:"); setAccNumber(sc.nextLong());
    }
    @Override public String getCreditCard() {
        return "The Account number " + getAccNumber() + " of " + getAccHolderName() + " in " + getBankName()
             + " bank is valid and authenticated for issuing the credit card.";
    }
}

public class BankAdapter {                                     // the tutorial calls this class Classroom2 / AdapterPatternDemo
    public static void main(String[] args) {
        CreditCard targetInterface = new BankCustomer();
        targetInterface.giveBankDetails(new Scanner("Asha\nSBI\n123456789\n"));   // scripted input instead of the keyboard
        System.out.println();
        System.out.println(targetInterface.getCreditCard());
    }
}

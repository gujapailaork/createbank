public class SavingsAccount extends BankAccount implements InterestBearing {
    private double interestRate = 0.02;
    
    public SavingsAccount(String accNo, Customer owner, double balance) {
        super(accNo, owner, balance);
    }
    
    public boolean withdraw(double amount) {
        if (amount <= getBalance()) {
            changeBalance(-amount);
            return true;
        }
        return false;
    }
    
    public double getInterestRate() {
        return interestRate;
    }

    public void applyInterest() {
        changeBalance(getBalance() * interestRate);
    }

    public void monthlyUpdate() {
        applyInterest();
    }
    
    public String toString() {
        return "[Savings] " + super.toString();
    }
}

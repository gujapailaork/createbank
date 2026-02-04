public class CurrentAccount extends BankAccount implements Overdraftable {
    
    private double overdraftLimit = 5000;
    
    public CurrentAccount(String accNo, Customer owner, double balance) {
        super(accNo, owner, balance);
    }
    
    public boolean withdraw(double amount) {
        if (getBalance() - amount >= -overdraftLimit) {
            changeBalance(-amount);
            return true;
        }
        return false;
    }
    
    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void monthlyUpdate() {
        
    }

    public String toString() {
        return "[Current] " + super.toString();
    }
}
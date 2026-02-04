public abstract class BankAccount implements MonthlyUpdatable {
    protected String accountNo;
    protected Customer owner;
    private double balance;
    
    public BankAccount (String accountNo, Customer owner, double balance){
        this.accountNo = accountNo;
        this.owner = owner;
        this.balance = balance;
    }
    
    public void deposit (double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    
    public abstract boolean withdraw(double amount);
    
    protected void changeBalance(double delta) {
        balance += delta;
    }
    
    public double getBalance() {
        return balance;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public String toString() {
        return accountNo + " Balance=" + balance;
    }
}
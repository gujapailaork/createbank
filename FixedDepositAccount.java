public class FixedDepositAccount extends BankAccount implements InterestBearing {
    private int monthsLeft;
    private double interestRate = 0.05;

    public FixedDepositAccount(String accNo, Customer owner,
                               double balance, int months) {
        super(accNo, owner, balance);
        this.monthsLeft = months;
    }

    public boolean withdraw(double amount) {
        if (monthsLeft > 0) return false;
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
        if (monthsLeft > 0) {
            monthsLeft--;
            applyInterest();
        }
    }

    public String toString() {
        return "[FixedDeposit] " + super.toString() +
               " monthsLeft=" + monthsLeft;
    }
}

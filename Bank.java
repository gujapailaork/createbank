import java.util.*;

public class Bank {
    private ArrayList<Customer> customers = new ArrayList<>();
    private ArrayList<BankAccount> accounts = new ArrayList<>();

    // CRUD Customer
    public void insertCustomer(Customer c) {
        customers.add(c);
    }

    public Customer findCustomerById(String id) {
        for (Customer c : customers)
            if (c.getId().equals(id)) return c;
        return null;
    }

    public void deleteCustomer(String id) {
        customers.remove(findCustomerById(id));
    }

    // Account
    public void openAccount(BankAccount acc) {
        accounts.add(acc);
    }

    public BankAccount findAccount(String accNo) {
        for (BankAccount a : accounts)
            if (a.getAccountNo().equals(accNo)) return a;
        return null;
    }

    // Transfer
    public boolean transfer(String from, String to, double amount) {
        BankAccount a = findAccount(from);
        BankAccount b = findAccount(to);

        if (a == null || b == null) return false;

        if (a.withdraw(amount)) {
            b.deposit(amount);
            return true;
        }
        return false;
    }

    public void monthlyUpdateAll() {
        for (BankAccount a : accounts)
            a.monthlyUpdate();
    }

    public void report() {
        for (BankAccount a : accounts)
            System.out.println(a);
    }
}

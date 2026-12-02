class Account {
    String holder;
    double balance;

    Account(String holder, double balance) {
        this.holder = holder;
        this.balance = balance;
    }

    // Main transfer method
    void transfer(double amount, Account to, String remark) {

        if (amount <= 0) {
            System.out.println("Invalid transfer amount.");
            return;
        }

        if (to == null || to == this) {
            System.out.println("Invalid destination account.");
            return;
        }

        if (balance >= amount) {
            balance -= amount;
            to.balance += amount;

            System.out.println("Transfer Successful!");
            System.out.println("From: " + holder);
            System.out.println("To: " + to.holder);
            System.out.println("Amount: Rs. " + amount);
            System.out.println("Remark: " + remark);
            System.out.println("--------------------");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    // Method 1
    void transfer(double amount, Account to) {
        transfer(amount, to, "Normal Transfer");
    }

    // Method 2
    void transfer(double amount, Account to, boolean notifyBySms) {
        String message = notifyBySms
                ? "SMS Notification Enabled"
                : "SMS Notification Disabled";

        transfer(amount, to, message);
    }

    // Method 3
    void transfer(Account to, double amount) {
        transfer(amount, to, "Reverse Parameter Order");
    }

    void display() {
        System.out.println(holder + " Balance: Rs. " + balance);
    }
}

public class BankingTransactions {
    public static void main(String[] args) {

        Account acc1 = new Account("Arun", 10000);
        Account acc2 = new Account("Kumar", 5000);

        acc1.transfer(1000, acc2);

        acc1.transfer(500, acc2, "Electricity Bill");

        acc2.transfer(200, acc1, true);

        acc1.transfer(acc2, 300);

        acc1.display();
        acc2.display();
    }
}
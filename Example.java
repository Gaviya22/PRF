class BankAccount {
    private double balance = 1000;

    // synchronized method to avoid data inconsistency
    public synchronized void withdraw(String user, double amount) {
        System.out.println(user + " is trying to withdraw " + amount);

        if (balance >= amount) {
            System.out.println("Processing " + user + "...");
            try {
                Thread.sleep(1000); // simulate delay
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            balance -= amount;
            System.out.println(user + " completed withdrawal. Remaining balance: " + balance);
        } else {
            System.out.println("Insufficient balance for " + user);
        }
    }
}

// Thread class
class UserThread extends Thread {
    BankAccount account;
    String userName;
    double amount;

    UserThread(BankAccount account, String userName, double amount) {
        this.account = account;
        this.userName = userName;
        this.amount = amount;
    }

    public void run() {
        account.withdraw(userName, amount);
    }
}

// Main class
public class BankSystem {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        // Multiple users (threads)
        UserThread u1 = new UserThread(account, "User1", 700);
        UserThread u2 = new UserThread(account, "User2", 500);

        u1.start();
        u2.start();
    }
}

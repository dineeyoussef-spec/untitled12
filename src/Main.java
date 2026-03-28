import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;

class BankAccount {
    String accountNumber;
    String name;
    double balance;

    BankAccount(String accNum, String n, double b) {
        accountNumber = accNum;
        name = n;
        balance = b;
    }

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) throws Exception {
        if (amount > balance) {
            throw new Exception("Not enough balance!");
        }
        balance -= amount;
    }

    double getBalance() {
        return balance;
    }
}


public class Main {

    static ArrayList<BankAccount> accounts = new ArrayList<>();

    public static void main(String[] args) {

        accounts.add(new BankAccount("111", "Dina", 500));
        accounts.add(new BankAccount("222", "Zahraa", 1000));


        JFrame login = new JFrame("Bank Login");
        login.setSize(300, 200);
        login.setLayout(null);

        JLabel l = new JLabel("Enter Account Number:");
        l.setBounds(50, 30, 200, 25);

        JTextField t = new JTextField();
        t.setBounds(50, 60, 200, 25);

        JButton btn = new JButton("Login");
        btn.setBounds(90, 100, 100, 30);

        login.add(l);
        login.add(t);
        login.add(btn);
        login.setVisible(true);

        btn.addActionListener(e -> {
            String input = t.getText();
            BankAccount user = null;

            for (BankAccount b : accounts) {
                if (b.accountNumber.equals(input)) {
                    user = b;
                    break;
                }
            }

            if (user == null) {
                JOptionPane.showMessageDialog(login, "Account not found!");
            } else {
                login.dispose();
                showBankUI(user);
            }
        });
    }


    static void showBankUI(BankAccount user) {
        JFrame f = new JFrame("Bank Account - " + user.name);
        f.setSize(350, 300);
        f.setLayout(null);

        JTextField amount = new JTextField();
        amount.setBounds(100, 50, 120, 25);

        JButton depositBtn = new JButton("Deposit");
        depositBtn.setBounds(30, 100, 120, 30);

        JButton withdrawBtn = new JButton("Withdraw");
        withdrawBtn.setBounds(180, 100, 120, 30);

        JButton balanceBtn = new JButton("Check Balance");
        balanceBtn.setBounds(100, 150, 150, 30);

        f.add(amount);
        f.add(depositBtn);
        f.add(withdrawBtn);
        f.add(balanceBtn);

        f.setVisible(true);


        depositBtn.addActionListener(e -> {
            try {
                double a = Double.parseDouble(amount.getText());
                user.deposit(a);
                JOptionPane.showMessageDialog(f, "Amount deposited!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f, "Invalid input!");
            }
        });


        withdrawBtn.addActionListener(e -> {
            try {
                double a = Double.parseDouble(amount.getText());
                user.withdraw(a);
                JOptionPane.showMessageDialog(f, "Amount withdrawn!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f, ex.getMessage());
            }
        });
        balanceBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(f, "Current Balance: " + user.getBalance());
        });
    }
}


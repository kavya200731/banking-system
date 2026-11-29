
import java.sql.*;

public class BankAccountDAO {

    // Insert Account
    public void insertAccount(BankAccount account, String type) {

        String query = "INSERT INTO bank_accounts VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, account.getAccountId());
            ps.setString(2, account.getCustomerName());
            ps.setString(3, type);
            ps.setDouble(4, account.getBalance());

            ps.executeUpdate();

            System.out.println("Account created successfully!");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Search Account
    public BankAccount searchAccount(int id) {

        String query =
            "SELECT * FROM bank_accounts WHERE accountId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String type = rs.getString("accountType");

                if (type.equalsIgnoreCase("Savings")) {
                    return new SavingsAccount(
                        rs.getInt("accountId"),
                        rs.getString("customerName"),
                        rs.getDouble("balance")
                    );
                } else {
                    return new CurrentAccount(
                        rs.getInt("accountId"),
                        rs.getString("customerName"),
                        rs.getDouble("balance")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

        return null;
    }

    // Update Balance
    public void updateBalance(int id, double balance) {

        String query =
            "UPDATE bank_accounts SET balance = ? WHERE accountId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, balance);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Balance updated successfully!");
            } else {
                System.out.println("Account not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Deposit
    public void deposit(int id, double amount) {

        BankAccount account = searchAccount(id);

        if (account != null && amount > 0) {

            double newBalance = account.getBalance() + amount;

            updateBalance(id, newBalance);

        } else {
            System.out.println("Invalid account or amount!");
        }
    }

    // Withdraw
    public void withdraw(int id, double amount) {

        BankAccount account = searchAccount(id);

        if (account != null && amount > 0) {

            if (account.getBalance() >= amount) {

                double newBalance = account.getBalance() - amount;

                updateBalance(id, newBalance);

            } else {
                System.out.println("Insufficient balance!");
            }

        } else {
            System.out.println("Invalid account or amount!");
        }
    }

    // Display Account
    public void displayAccount(BankAccount account) {

        if (account != null) {

            System.out.println("\n===== ACCOUNT DETAILS =====");

            System.out.println("Account ID: " +
                account.getAccountId());

            System.out.println("Customer Name: " +
                account.getCustomerName());

            System.out.println("Balance: " +
                account.getBalance());

            System.out.println("Interest: " +
                account.calculateInterest());

        } else {
            System.out.println("Account not found!");
        }
    }
}

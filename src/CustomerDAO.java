import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerDAO {

    // Add Customer
    public static void addCustomer(String name,
                                   double balance,
                                   int passCode) {

        try {
            Connection con = DatabaseConnection.getConnection();

            String query =
                    "INSERT INTO customer(cname, balance, pass_code) VALUES(?, ?, ?)";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setString(1, name);
            pst.setDouble(2, balance);
            pst.setInt(3, passCode);

            pst.executeUpdate();

            System.out.println("Customer Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Deposit Money
    public static void depositMoney(int accNo,
                                    double amount) {

        try {
            Connection con = DatabaseConnection.getConnection();

            String query =
                    "UPDATE customer SET balance = balance + ? WHERE ac_no = ?";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setDouble(1, amount);
            pst.setInt(2, accNo);

            int rows = pst.executeUpdate();

            if (rows > 0)
                System.out.println("Money Deposited Successfully!");
            else
                System.out.println("Account Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Withdraw Money
    public static void withdrawMoney(int accNo,
                                     double amount) {

        try {
            Connection con = DatabaseConnection.getConnection();

            String query =
                    "UPDATE customer SET balance = balance - ? " +
                    "WHERE ac_no = ? AND balance >= ?";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setDouble(1, amount);
            pst.setInt(2, accNo);
            pst.setDouble(3, amount);

            int rows = pst.executeUpdate();

            if (rows > 0)
                System.out.println("Money Withdrawn Successfully!");
            else
                System.out.println("Insufficient Balance or Account Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Check Balance
    public static void checkBalance(int accNo) {

        try {
            Connection con = DatabaseConnection.getConnection();

            String query =
                    "SELECT balance FROM customer WHERE ac_no = ?";

            PreparedStatement pst =
                    con.prepareStatement(query);

            pst.setInt(1, accNo);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "Current Balance = " +
                        rs.getDouble("balance"));

            } else {

                System.out.println("Account Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View All Customers
    public static void viewCustomers() {

        try {

            Connection con = DatabaseConnection.getConnection();

            String query = "SELECT * FROM customer";

            PreparedStatement pst =
                    con.prepareStatement(query);

            ResultSet rs = pst.executeQuery();

            System.out.println("\n=================================");
            System.out.println("ACC_NO\tNAME\tBALANCE");
            System.out.println("=================================");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("ac_no") + "\t" +
                        rs.getString("cname") + "\t" +
                        rs.getDouble("balance")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Transfer Money
    public static void transferMoney(int senderAcc,
                                     int receiverAcc,
                                     double amount) {

        try {

            Connection con = DatabaseConnection.getConnection();

            String withdrawQuery =
                    "UPDATE customer SET balance = balance - ? " +
                    "WHERE ac_no = ? AND balance >= ?";

            PreparedStatement pst1 =
                    con.prepareStatement(withdrawQuery);

            pst1.setDouble(1, amount);
            pst1.setInt(2, senderAcc);
            pst1.setDouble(3, amount);

            int rows = pst1.executeUpdate();

            if (rows > 0) {

                String depositQuery =
                        "UPDATE customer SET balance = balance + ? " +
                        "WHERE ac_no = ?";

                PreparedStatement pst2 =
                        con.prepareStatement(depositQuery);

                pst2.setDouble(1, amount);
                pst2.setInt(2, receiverAcc);

                pst2.executeUpdate();

                System.out.println("Money Transferred Successfully!");

            } else {

                System.out.println(
                        "Insufficient Balance or Sender Account Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
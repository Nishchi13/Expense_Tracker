/*
=================================================
PROJECT : Personal Expense & Budget Tracker
TECH    : Core Java + JDBC + MySQL
TYPE    : Console Application
=================================================
*/

import java.sql.*;
import java.util.*;

// ================= DB CONNECTION CLASS =================
class DBConnection {

    static final String URL =
        "jdbc:mysql://localhost:3306/expense_db?useSSL=false&serverTimezone=UTC";
    static final String USER = "root";
    static final String PASS = "************"; // your MySQL password

    public static Connection getConnection() throws Exception {
        // Load MySQL JDBC Driver
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
}

// ================= MAIN APPLICATION =================
public class ExpenseTracker {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== PERSONAL EXPENSE & BUDGET TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Set Monthly Budget");
            System.out.println("4. View Budget Status");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addExpense();
                case 2 -> viewExpenses();
                case 3 -> setBudget();
                case 4 -> viewBudgetStatus();
                case 5 -> {
                    System.out.println("Thank you for using Expense Tracker 💙");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // ================= ADD EXPENSE =================
    static void addExpense() {
        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter category: ");
            String category = sc.nextLine();

            System.out.print("Enter description: ");
            String desc = sc.nextLine();

            String sql =
                "INSERT INTO expenses(amount, category, description) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setString(2, category);
            ps.setString(3, desc);
            ps.executeUpdate();

            System.out.println("Expense added successfully ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= VIEW EXPENSES =================
    static void viewExpenses() {
        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM expenses";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\nID | Amount | Category | Description | Date");
            System.out.println("---------------------------------------------");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getDouble("amount") + " | " +
                    rs.getString("category") + " | " +
                    rs.getString("description") + " | " +
                    rs.getDate("expense_date")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= SET BUDGET =================
    static void setBudget() {
        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter monthly budget: ");
            double budget = sc.nextDouble();

            String sql = "UPDATE budget SET amount=? WHERE id=1";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, budget);
            ps.executeUpdate();

            System.out.println("Monthly budget updated 💰");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= VIEW BUDGET STATUS =================
    static void viewBudgetStatus() {
        try (Connection con = DBConnection.getConnection()) {

            Statement st1 = con.createStatement();
            ResultSet rs1 =
                st1.executeQuery("SELECT amount FROM budget WHERE id=1");
            rs1.next();
            double budget = rs1.getDouble(1);

            Statement st2 = con.createStatement();
            ResultSet rs2 =
                st2.executeQuery("SELECT SUM(amount) FROM expenses");
            rs2.next();
            double spent = rs2.getDouble(1);

            System.out.println("\nTotal Budget   : " + budget);
            System.out.println("Total Spent    : " + spent);
            System.out.println("Remaining Amt : " + (budget - spent));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

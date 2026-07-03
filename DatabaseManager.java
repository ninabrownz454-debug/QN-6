// Requires UCanAccess and dependencies on classpath:
//   ucanaccess-5.0.1.jar
//   jackcess-3.0.1.jar
//   hsqldb-2.7.2.jar (or compatible)
//   commons-lang3-3.12.0.jar
//   commons-logging-1.2.jar

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {

    private static final String DB_URL = "jdbc:ucanaccess://C:/data/Wazalendo.accdb";

    public Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS Members ("
                + "MemberID TEXT(20) PRIMARY KEY, "
                + "FullName TEXT(100), "
                + "NIN TEXT(14), "
                + "Phone TEXT(10), "
                + "Deposit DOUBLE"
                + ")";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Members table created/verified successfully.");
        } catch (SQLException e) {
            System.err.println("Error creating table: " + e.getMessage());
        }
    }

    public boolean insertMember(String memberId, String fullName, String nin, String phone, double deposit) {
        String sql = "INSERT INTO Members (MemberID, FullName, NIN, Phone, Deposit) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, memberId);
            pstmt.setString(2, fullName);
            pstmt.setString(3, nin);
            pstmt.setString(4, phone);
            pstmt.setDouble(5, deposit);
            pstmt.executeUpdate();

            System.out.println("Member registered successfully: " + fullName);
            return true;

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
            return false;
        }
    }
}

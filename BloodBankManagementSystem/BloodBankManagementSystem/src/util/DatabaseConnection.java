package util;

/**
 * DatabaseConnection.java
 * -----------------------
 * OPTIONAL / NOT USED in this version of the project.
 *
 * This console version of the Blood Bank Management System stores all
 * data in memory using ArrayLists (see BloodBankService.java), as
 * requested - there is NO database connection in this project.
 *
 * This file exists only to match the requested project structure and to
 * show where database connectivity WOULD go if this project were later
 * upgraded to use a real database (e.g. MySQL via JDBC).
 *
 * If you upgrade this project later, you would typically write something
 * like this here:
 *
 *   public class DatabaseConnection {
 *       private static final String URL = "jdbc:mysql://localhost:3306/bloodbank_db";
 *       private static final String USER = "root";
 *       private static final String PASSWORD = "root";
 *
 *       public static Connection getConnection() throws SQLException {
 *           return DriverManager.getConnection(URL, USER, PASSWORD);
 *       }
 *   }
 *
 * For now, this class is intentionally left as a placeholder with no logic.
 */
public class DatabaseConnection {

    // Intentionally empty - no database is used in this version.
    // Kept only to match the requested folder/project structure.
}

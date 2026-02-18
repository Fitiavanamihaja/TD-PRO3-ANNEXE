package invoice.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBConnection {

        private final String url = "jdbc:postgresql://localhost:5432/invoice_db";
        private final String user = "postgres";
        private final String password = "your_password";

        public Connection getConnection() throws SQLException {
            return DriverManager.getConnection(url, user, password);

}




}

package invoice.repository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

 public class InvoiceRepository {

        public void getInvoiceTotal(int invoiceId) {

            String sql = """
            SELECT SUM(quantity * unit_price) AS total
            FROM invoice_line
            WHERE invoice_id = ?
        """;

            try (Connection conn = new DBConnection().getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, invoiceId);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    System.out.println("Total facture : " + rs.getBigDecimal("total"));
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}

import java.sql.Connection;

public class test {
    public static void main(String[] args) {
        Connection con = DBConnection.getConnection();

        if (con != null) {
            System.out.println("MySQL DB connection successful!");
        } else {
            System.out.println("Failed to connect to MySQL!");
        }
    }
}
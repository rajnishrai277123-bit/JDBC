import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class JDBCDeleteDemo {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/myDb", "root", "swadha");
            Statement statement = con.createStatement();
            // String query = "select *from student";
            String query="DELETE FROM student where id=2";
            int update= statement.executeUpdate(query);
            System.out.println("Inserted "+update+ "rows ");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

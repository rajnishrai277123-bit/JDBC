import java.sql.Connection;
//import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

//import static java.lang.Class.forName;

public class JDBCDemo {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/myDb", "root", "swadha");
            Statement statement = con.createStatement();
            String query = "select *from student";
            ResultSet rs = statement.executeQuery(query);
            System.out.println("---------Read data------");
            while (rs.next())
            {
                System.out.println(rs.getInt("id")+ " |"+rs.getString("stdName")+" |"+
                        rs.getInt("age"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}





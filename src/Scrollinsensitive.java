import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Scrollinsensitive {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/myDb", "root", "swadha");
            Statement statement = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
            String query = "select *from student";
            ResultSet rs = statement.executeQuery(query);
            System.out.println("---------Scroll insensitive------");

            rs.last();
            System.out.println("last Row:"+rs.getInt("id"));
            System.out.println("last Row:"+rs.getString("stdName"));

            rs.first();
            System.out.println("last Row:"+rs.getInt("id"));
            System.out.println("last Row:"+rs.getString("stdName"));

            rs.absolute(1);
            System.out.println("last Row:"+rs.getInt("id"));
            System.out.println("last Row:"+rs.getString("stdName"));
           // System.out.println("last Row:"+rs.getInt("age"));
           /* while (rs.next())
            {
                System.out.println(rs.getInt("id")+ " |"+rs.getString("stdName")+" |"+
                        rs.getInt("age"));
            }*/
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

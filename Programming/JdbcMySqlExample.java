import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
public class JdbcMySqlExample{
    private static final String URL = "jdbc:mysql://localhost:3306/school_db";
    private static final String USER ="root";
    private static final String PASSWORD ="123456";
    public static void main(String[] args){
        String insertSql = "INSERT INTO students (name, email) VALUES (?, ?)";
        String selectSql = "SELECT id, name, email FROM students";
        try(Connection con=DriverManager.getConnection(URL, USER, PASSWORD);
        PreparedStatement ps=con.prepareStatement(insertSql);
        Statement s=con.createStatement()){
            System.out.println("Connected to MySQL successfully.");
            ps.setString(1, "Pranav Phiske");
            ps.setString(2, "pranavexample@yahoo.com");
            int rowsInserted=ps.executeUpdate();
            System.out.println("Rows inserted:"+rowsInserted);
            try(ResultSet rs=s.executeQuery(selectSql)){
                System.out.println("\nStudent Records:");
                while(rs.next()){
                    int id=rs.getInt("id");
                    String name=rs.getString("name");
                    String email=rs.getString("email");
                    System.out.println("ID: %d | Name: %s | Email: %s%n"+id+name+email);
                }
            }
        }
        catch(Exception e){
            System.err.println("Database error:"+e.getMessage());
            e.printStackTrace();
        }
    }}
//sample jdbc to fetch data from products database
import java.sql.*;
public class JdbcSample{
    private static final String URL = "jdbc:mysql://localhost:3306/products_db";
    private static final String USER = "root";
    private static final String PASSWORD = "123456";
    public static void main(String[] args){
        String InsertSql= "INSERT INTO products_db(id, name, price, qty) VALUES(?, ?, ?, ?)";
        String selectSQl= "SELECT * FROM products_db";
        try(Connection c=DriverManager.getConnection(URL, USER, PASSWORD);
        PreparedStatement ps=c.prepareStatement(InsertSql);
        Statement s=c.createStatement()){
            System.out.print("Connected to MySQL Successfully!!");
            ps.setInt(1, 6966);
            ps.setString(2, "LG Television");
            ps.setFloat(3, 50000);
            ps.setInt(4, 50);
            int rows=ps.executeUpdate();
            System.out.print("Rows inserted:"+rows);
            try(ResultSet r=s.executeQuery(selectSQl)){
                System.out.print("Product Details:");
                while(r.next()){
                    int ID=r.getInt("id:");
                    String name=r.getString("name:");
                    float price=r.getFloat("price:");
                    int qty=r.getInt("Quantity:");
                }
            }
        }
        catch(Exception e){
            System.err.println("Database Error:"+e.getMessage());
            e.printStackTrace();
        }
    }
}

import java.sql.*; 
 
public class JDBCExample { 
    public static void main(String[] args) { 
        
        String url = "jdbc:mysql://localhost:3306/college"; // database name: college 
        String user = "root"; // your DB username 
        String password = "your_password"; // your DB password 
 
        // JDBC variables for opening, executing, and closing 
        Connection conn = null; 
        Statement stmt = null; 
        ResultSet rs = null; 
 
        try { 
            // Step 1: Load MySQL JDBC Driver 
            Class.forName("com.mysql.cj.jdbc.Driver"); 
 
            // Step 2: Establish the connection 
            conn = DriverManager.getConnection(url, user, password); 
            System.out.println("Connected to the database!");
               // Step 3: Create Statement object 
            stmt = conn.createStatement(); 
 
            // Step 4: Execute INSERT query 
            String insertQuery = "INSERT INTO students (id, name, age) VALUES (101, 'John', 20)"; 
            int rowsInserted = stmt.executeUpdate(insertQuery); 
            System.out.println(rowsInserted + " row(s) inserted."); 
 
            // Step 5: Execute SELECT query 
            String selectQuery = "SELECT * FROM students"; 
            rs = stmt.executeQuery(selectQuery); 
 
            // Step 6: Process the ResultSet 
            System.out.println("Student Records:"); 
            while (rs.next()) { 
                int id = rs.getInt("id"); 
                String name = rs.getString("name"); 
                int age = rs.getInt("age"); 
 
                System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age); 
            } 
 
        } catch (Exception e) {
                e.printStackTrace(); 
        } finally { 
            // Step 7: Close all connections 
            try { 
                if (rs != null) rs.close(); 
                if (stmt != null) stmt.close(); 
                if (conn != null) conn.close(); 
                System.out.println("Database connection closed."); 
            } catch (SQLException ex) { 
                ex.printStackTrace(); 
            } 
        } 
    } 
} 

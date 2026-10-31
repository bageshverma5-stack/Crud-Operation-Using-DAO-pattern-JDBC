import java.sql.*;
class DBConnection{
	public static final String url = "jdbc:mysql://localhost:3306/tcs";
	public static final String user = "root";
	public static final String pwd = "5622";
	
	 public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, pwd);
    }
}
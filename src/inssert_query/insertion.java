package inssert_query;
import java.sql.*;
import java.sql.DriverManager;

public class insertion {

	public static void main(String[] args)throws Exception {
		String url="jdbc:mysql://localhost:3306/temp";
		String uname="root";
		String pass="1606";
		String querry="insert into work values(4,'adi')";
		Class.forName("com.mysql.jdbc.Driver");
		Connection con=DriverManager.getConnection(url,uname,pass);
		Statement st =con.createStatement();
		int count=st.executeUpdate(querry);
		System.out.println(count+"row/s affected");
		st.close();
		con.close();
	}

}

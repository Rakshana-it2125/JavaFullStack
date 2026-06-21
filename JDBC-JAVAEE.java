package pack;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.*;

public class Db {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/javalearn","root","root");
		    Statement statement =con.createStatement();	
//		    int rows = statement.executeUpdate("INSERT INTO studentinfo(id,name) VALUES(1,'RAKS')"); //update and  execute the query
		    ResultSet result = statement.executeQuery("select * from studentinfo"); //only execute the query
//		    ResultSet result = statement.executeQuery("DELETE FROM studentinfo where id =2"); //only execute the query
		    while(result.next())
		    {
//		    	System.out.print(result.getString(1)+" "+result.getString(2));
		    	System.out.print(result.getString("id")+" "+result.getString("name"));
		    }
		    
		    result.close();
 		    statement.close();
		    con.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

	}

}

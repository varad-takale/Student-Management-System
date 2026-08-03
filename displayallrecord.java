import java.io.*;
import java.sql.*;

public class displayallrecord
{
	public static void display() 
	{	   	
	 try
	  {
		DOA db=new DOA();
		Connection conn=db.getConnection();
				
	    String selectQuery = "select * from  records";
	    	    
	    PreparedStatement preparedStatement = conn.prepareStatement(selectQuery);

	    ResultSet result = preparedStatement.executeQuery();
	      	      
	    while (result.next())
        {
	    	System.out.print("rollno= "+result.getString(1));
	    	System.out.print("  Name= "+result.getString(2));
	    	System.out.print("  m1= "+result.getString(3));
	    	System.out.print("  m2= "+result.getString(4));
	    	System.out.print("  m3= "+result.getString(5));
	    	System.out.print("  per= "+result.getString(6));
	    	System.out.println();
	    }    
	  }
	  catch(Exception e)
	  {
		System.out.println(e);
	  }
    }
}


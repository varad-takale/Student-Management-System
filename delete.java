import java.io.*;
import java.sql.*;

public class delete 
{
	public static void delete() 
	{	   	
	 try
	  {
		DOA db=new DOA();
		Connection conn=db.getConnection();
				
 	    BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
	   
	    System.out.println("Enter User rollno which want to delete");
	    int rollno=Integer.parseInt(br.readLine());
	   	   
	    String deleteQuery = "delete from records where rollno=?";
		PreparedStatement preparedStatement;
		
		preparedStatement = conn.prepareStatement(deleteQuery);
		preparedStatement.setString(1, rollno+"");
			
		int count = preparedStatement.executeUpdate();
		
		if(count==0)		
   		   System.out.println("No Recored Found with rollno= !!!"+rollno);
		else
		   System.out.println("Total "+count + " Records Deleted !!!");
	 }
	 catch(Exception e)
	 {
		 System.out.println(e);
	 }
  }
}

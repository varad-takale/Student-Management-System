import java.io.*;
import java.sql.*;

public class update 
{
	public static void update() 
	{	   	
	 try
	  {
		DOA db=new DOA();
		Connection conn=db.getConnection();
				
 	    BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
	   
	    System.out.println("Enter User rollno to modify");
	    int rollno=Integer.parseInt(br.readLine());

 	    System.out.println("Enter new User Name");
	    String name=br.readLine();
	   	   
	    System.out.println("Enter new m1");
	    String m1=br.readLine();
	    
	    System.out.println("Enter new m2");
	    String m2=br.readLine();
	    
	    System.out.println("Enter new m3");
	    String m3=br.readLine();
	    
	    System.out.println("Enter per");
	    String per=br.readLine();
	   	   
		String selectquery = "update records set name=?,pass=? where id=?";

		PreparedStatement pstmt = null;
		pstmt = conn.prepareStatement(selectquery);

		pstmt.setString(1, rollno+"");
		
		pstmt.setString(2,name);

		pstmt.setString(3,m1+"");
		pstmt.setString(4,m2+"");

		pstmt.setString(5,m2+"");

		pstmt.setString(6,per+"");

				
		int count = pstmt.executeUpdate();
		
		if(count==0)		
   		   System.out.println("No Recored Found with rollno= "+rollno);
		else
			System.out.println("Record rollno "+rollno+ " Data Successfully Updated !!!");
	 }
	 catch(Exception e)
	 {
		 System.out.println(e);
	 }
  }
}

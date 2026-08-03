import java.io.*;
import java.sql.*;

public class insertintodatabase 
{
	public static void insert() 
	{	   	
	 try
	  {
		DOA db=new DOA();
		Connection conn=db.getConnection();
				
 	    BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
	   
	    System.out.println("Enter rollno");
	    int rollno=Integer.parseInt(br.readLine());

 	    System.out.println("Enter  Name");
	    String name=br.readLine();
	   	   
	    System.out.println("Enter m1");
	    int m1=Integer.parseInt(br.readLine());
	    
	    System.out.println("Enter m2");
	    int m2=Integer.parseInt(br.readLine());
	    
	    
	    System.out.println("Enter m3");
	    int m3=Integer.parseInt(br.readLine());
	    
	 	   
	     System.out.println("Enter per");
	     float per=((m1+m2+m3)*100)/300;

	   	   
	    String insertQuery = "insert into records values(?,?,?,?,?,?)";
	    PreparedStatement   preparedStatement ;
		
	    preparedStatement = conn.prepareStatement(insertQuery);
	    preparedStatement.setString(1,rollno+"");
	    preparedStatement.setString(2,name);
	    preparedStatement.setString(3,m1+"");
	    preparedStatement.setString(4,m2+"");
	    preparedStatement.setString(5,m3+"");
	    preparedStatement.setString(6,per+"");
			
	    preparedStatement.executeUpdate();
	    System.out.println("Data  Successfully Inserted !!!");
	 }
	 catch(Exception e)
	 {
		 System.out.println(e);
	 }
  }
}

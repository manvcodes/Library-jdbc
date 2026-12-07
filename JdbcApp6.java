package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class JdbcApp6 {
	
static String driver="oracle.jdbc.OracleDriver";
static String DBurl="jdbc:oracle:thin:@localhost:1521:FREE";
static String uname="c##manvitha";
static String pwd="1234";

Scanner sc=new Scanner(System.in);

Connection getCon() {
	Connection con=null;
	try {
		Class.forName(driver);
		con=DriverManager.getConnection(DBurl,uname,pwd);
		
	}
	catch(Exception e) {
		e.printStackTrace();
	}
	return con;
}
public void meth1() {
	try {
		Connection con=getCon();
		PreparedStatement ps1=con.prepareStatement("insert into library values(?,?,?,?,?)");
		PreparedStatement ps2=con.prepareStatement("select * from library");
		PreparedStatement ps3=con.prepareStatement("update library set bookcost=? where bookid=? ");
		PreparedStatement ps4=con.prepareStatement("select * from library where bookid=?");
		PreparedStatement ps5=con.prepareStatement("delete from library where bookid=?");



	while(true) {
	System.out.println("\nImplementing Library database");
	System.out.println("\n1)Adding data to Library\n2)Displaying the data\n3)Updating the data based on book id\n4)Retrieving a record based on book id\n5)Deleting the data based on book id \n6)exit");
      int choice=Integer.parseInt(sc.nextLine());
      switch(choice) {
      case 1:
    	  System.out.println("Inserting data into library");
    	  
    	  System.out.println("Enter book id");
    	  String book_id1=sc.nextLine();
    	  System.out.println("Enter book name");
    	  String book_name1=sc.nextLine();
    	  System.out.println("Enter author name");
    	  String author_name1=sc.nextLine();
    	  System.out.println("Enter book genre");
    	  String genre1=sc.nextLine();
    	  System.out.println("Enter book cost");
    	  int cost1=Integer.parseInt(sc.nextLine());
    	  ps1.setString(1, book_id1);
    	  ps1.setString(2, book_name1);
    	  ps1.setString(3, author_name1);
    	  ps1.setString(4, genre1);
    	  ps1.setInt(5, cost1);
           int rowCount1=ps1.executeUpdate();
           if(rowCount1==1)
        	   System.out.println(book_id1+" record inserted");
           else
        	   System.out.println("Data not inserted");
           break;
      case 2:
    	  System.out.println("\nDisplaying data");
    	  ResultSet rs1=ps2.executeQuery();
    	  while(rs1.next()) {
    		  System.out.println(rs1.getString(1)+" "+rs1.getString(2)+" "+rs1.getString(3)+" "+rs1.getString(4)+" "+rs1.getInt(5));
    	  }
    	  break;
      case 3:
    	  System.out.println("\nUpdating data based on book id");
    	  System.out.println("Enter book id");
    	  String book_id2=sc.nextLine();
    	  System.out.println("Enter book cost");
    	  int cost2=Integer.parseInt(sc.nextLine());
    	  ps3.setInt(1,cost2);
    	  ps3.setString(2, book_id2);
    	  int rowCount2=ps3.executeUpdate();
          if(rowCount2==1)
       	   System.out.println("book cost updated");
          else
       	   System.out.println("Data not updated");
    	  
    	  break;
      case 4:
    	  System.out.println("\nRetrieving a record based on book id");
    	  System.out.println("Enter book id");
    	  String book_id3=sc.nextLine();
    	  ps4.setString(1, book_id3);
    	  ResultSet rs2=ps4.executeQuery();
    	  if(rs2.next())
    		  System.out.println(rs2.getString(1)+" "+rs2.getString(2)+" "+rs2.getString(3)+" "+rs2.getString(4)+" "+rs2.getInt(5));
    	  else
    		  System.out.println("No data found");

    	  break;
      case 5:
    	  System.out.println("\nDeleting data based on book id");
    	  System.out.println("Enter book id");
    	  String book_id4=sc.nextLine();
    	  ps5.setString(1, book_id4);
    	 int rowCount3=ps5.executeUpdate();
    	 if(rowCount3==1)
         	   System.out.println("book data deleted");
            else
         	   System.out.println("Data not deleted");
    	  break;
      case 6:
    	  System.out.println("\nThankyou!!");
    	  System.exit(0);
  
       
      }
	}
	}
	catch(Exception e ) {
		e.printStackTrace();
	}
}
public static void main(String[] args) {
	JdbcApp6 obj=new JdbcApp6();
	obj.meth1();
}
}

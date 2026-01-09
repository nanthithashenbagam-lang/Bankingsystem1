package simple;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
public class bank {
	 static Scanner sc=new Scanner(System.in);
	 public static void registeruser(Connection con) throws SQLException{
		 String query="insert into user1(name,email,pin)values(?,?,?)";
		 System.out.println("Enter the name:");
		 String name=sc.next();
		 System.out.println("Enter the email:");
		 String email=sc.next();
		 System.out.println("Enter the pin:");
		 int pin=sc.nextInt();
		 PreparedStatement ps=con.prepareStatement(query);
		 ps.setString(1, name);
		 ps.setString(2,email);
		 ps.setInt(3, pin);
		 int rows=ps.executeUpdate();
		 if(rows>0) {
			 System.out.println("Resigister sucessfully");
		 }
	 }
	 public static void  CreateAccount(Connection con) throws SQLException{
		    String query = "INSERT INTO accounts(name,email,pin) VALUES(?,?,?)";
		    System.out.println("Enter the name:");
		    String name=sc.next();
		    System.out.println("Enter email:");
		    String email = sc.next();
		    System.out.println("Enter the pin:");
			 int pin=sc.nextInt();
			 System.out.println("Enter the balance:");
			 int balance=sc.nextInt();
			 PreparedStatement ps=con.prepareStatement(query);
			 ps.setString(1, name);
			 ps.setString(2,email);
			 ps.setInt(3, pin);
			 ps.setInt(4, balance);
			 int rows=ps.executeUpdate();
			 if(rows>0) {
				 System.out.println("Account Created");
				 String query1="select account_num from accounts where email=?";
				 PreparedStatement ps1 = con.prepareStatement(query1);
				 ps1.setString(1, email);
				 ResultSet rs = ps1.executeQuery();
				 rs.next();
				 System.out.println("Account number:"+rs.getInt(1));
			 }
		 }
			 
	 public static void  loginuser(Connection con) throws SQLException{
		 String query = "SELECT * FROM user WHERE email=? AND pin=?";
	        System.out.println("Enter email:");
	        String email = sc.next();
	        System.out.println("Enter pin:");
	        int pin = sc.nextInt();
	        PreparedStatement ps = con.prepareStatement(query);
	        ps.setString(1, email);
	        ps.setInt(2, pin);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            System.out.println("Login Successful ");
	            int choice;
	            do {
	            System.out.println("Enter choice 1.Create Account 2.Login to account 3.Logout");
	            choice=sc.nextInt();
	            switch (choice){
	            case 1:{
                    CreateAccount(con);
                    break;
	            }
                case 2:{
                   LoginAccount(con);
                    break;
                }
                case 3:{
                    System.out.println("Thank you ");
                    break;
                }
	            }
        } while (choice != 3);

    } else {
        System.out.println("passwrod or username is wrong");
    }
	 }
	 
		 public static void LoginAccount(Connection con) {
			    System.out.println("Enter mailid:");
			    String email = sc.next();
			    System.out.println("Enter the pin:");
			    int pin=sc.nextInt();
			    String query = "SELECT * FROM accounts WHERE email=? and pin=?";
			    PreparedStatement ps = con.prepareStatement(query);
			    ps.setString(1, email);
			    ps.setInt(2, pin);
			    ResultSet rs = ps.executeQuery();
			    if (rs.next()) {
			        System.out.println("Account Login Successful");
			        int choice ;
			        do {
			            System.out.println("Enter a choice:1.Credit 2.Debit 3.Transfer 4.Check Balance 5.Exit");
			            choice = sc.nextInt();
			            switch (choice) {
			                case 1:{
			                    Creditamount(email,con);
			                    break;
			                }
			                case 2:{
			                    debitamount(email,con);
			                    break;
			                }
			                case 3:{
			                    transferamount(email,con);
			                    break;
			                }
			                case 4:{
			                	checkbalance(email,con);
			                }
			                case 5:
			                    System.out.println("Logged out successfully");
			                    break;
			            }
			        } while (choice != 5);
			    } else {
			        System.out.println("Account not found ");
			    }
			}
		
	 public static void main(String[] args) {
		 int choice;
		 String url="jdbc:mysql://localhost:3306/bankingsystem";
			String username="root";
			String password="tiger";
			Connection  con;
			try {
			 con=DriverManager.getConnection(url,username,password);
		 do {
		 System.out.println("Enter tha choice 1.Register 2.Login 3.Exit");
		 choice=sc.nextInt();
		 switch(choice) {
		 case 1:{
			 registeruser(con);
			 break;
		 }
		 case 2:{
			 loginuser(con);
			 break;
		 }
		 case 3:{
			 System.out.println("Thank you");
		 }
		 }
	 }while(choice!=3);

}
			catch(Exception e) {
				System.out.println(e);
			}

	 }
}



			
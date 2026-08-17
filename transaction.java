import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java .sql.ResultSet;
import java.util.Scanner;
public class transaction {
    private static final String url="jdbc:mysql://localhost:3306/bank";
    private static final String username="root";
    private static final String pasword="YOUR_PASSWORD";

    public static void main(String[] args) {
    try{
        Class.forName("com.mysql.cj.jdbc.Driver");
    }catch(ClassNotFoundException e){
        System.out.println(e.getMessage());
    }
    try{
        Connection con=DriverManager.getConnection(url,username,pasword);
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the amount you want");
        int money=sc.nextInt();
        con.setAutoCommit(false);
        String devit="UPDATE ACCOUNT SET BALANCE =BALANCE- ? WHERE ID=?";
        String credit="UPDATE ACCOUNT SET BALANCE =BALANCE+ ? WHERE ID=?";
        PreparedStatement dpstmt=con.prepareStatement(devit);
        PreparedStatement cpstmt=con.prepareStatement(credit);
        dpstmt.setInt(1, money);
        dpstmt.setInt(2, 1);
        cpstmt.setInt(1, money);
        cpstmt.setInt(2, 2);
        if(isSufficient( con ,1,money)==true){
            int n=dpstmt.executeUpdate();
            int m=cpstmt.executeUpdate();
            con.commit();
            System.out.println("amount "+ money +"has devited from account 1");
        }
        else{
            con.rollback();
            System.out.println("not sufficient amount");
        }
        
    }catch(SQLException e){
        System.out.println(e.getMessage());
    }
    }
    static boolean isSufficient(Connection con,int id,int amount){
        
        try{
            String query="select balance from account where id=?";
            PreparedStatement pstmt=con.prepareStatement(query);
            pstmt.setInt(1, id);
            ResultSet rst =pstmt.executeQuery();
            if(rst.next()){
                int bal=rst.getInt("balance");
                if(amount>bal){
                    return false;
                }
                else{
                    return true;
                }
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return false;
    }
    
}

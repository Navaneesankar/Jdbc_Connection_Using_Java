import java.sql.*;
import java.util.Map;

/*
     1)Import the package(Go to the website and download the JAR file and import)
     2)Load and register the driver(It done automatically)
     3)Establish the connection
     4)Create a statement
     5)Execute the statement
     6)Process the results
     7)Close the connection
 */
public class Main {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");//2nd Step


        String url="jdbc:mysql://localhost:3306/jdbcdemo";
        String username="root";
        String password="Navanee12@";
        Connection con= DriverManager.getConnection(url,username,password);//3rd Step

        Statement st=con.createStatement();//4th step


        String sql="select * from student where phoneno='12345'";//5th step
       ResultSet rs= st.executeQuery(sql);
       while(rs.next()) {;//to Skip the Headers like rollno,name,phoneno
           System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));//6th Step
       }

        con.close();//7th step
    }}
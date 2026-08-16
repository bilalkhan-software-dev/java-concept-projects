package StudentManagementApp;


import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;

public class StudentDao {
    public static boolean insertStudentToDataBase(Student stu){
       boolean flag = false ;
        try {
            Connection con = ConnectionProvider.createC();
            String query = "insert into student(sname,scity,semail,sphoneNum, sid) values (?,?,?,?,?)";

            PreparedStatement preparedStatement = con.prepareStatement(query);
            preparedStatement.setString(1,stu.getName());
            preparedStatement.setString(2, stu.getCity());
            preparedStatement.setString(3, stu.getEmail());
            preparedStatement.setString(4, stu.getPhoneNum());
            preparedStatement.setInt(5,stu.getId());
            preparedStatement.execute();
            flag = true ;
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return flag ;
    }

    public static boolean deleteDataOfStudent(int userID ){
        boolean flag = false;

        try {
            Connection con = ConnectionProvider.createC();
            String query = "delete  from student where sid = ?";
            PreparedStatement preparedStatement = con.prepareStatement(query);
            preparedStatement.setInt(1, userID);
            preparedStatement.executeUpdate();
            flag = true;
            con.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return flag ;
    }

    public static void readDataFromDataBase(){

        try {
         Connection con = ConnectionProvider.createC();
         String query = "select * from student;" ;
            Statement statement = con.createStatement();
            ResultSet set = statement.executeQuery(query);

            while (set.next()){
                int id = set.getInt(1);
                String name = set.getString(2);
                String city = set.getString(3);
                String email = set.getString(4);
                String phoneNum = set.getString(5);
                System.out.println("--------------++++++++++++++++++++++++++++++---------------");
                System.out.println("ID : " + id);
                System.out.println("Name : " + name);
                System.out.println("City : " + city);
                System.out.println("Email : " + email);
                System.out.println("Phone Number : " + phoneNum);
                System.out.println("--------------++++++++++++++++++++++++++++++---------------");

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean updateDataFromDataBase(Student stu ){
        boolean flag = false ;
        try {
            Connection con = ConnectionProvider.createC();
            String query = "UPDATE student SET  semail = ?, sphoneNum = ? where sid = ?";

            PreparedStatement preparedStatement = con.prepareStatement(query);
            preparedStatement.setString(1,stu.getEmail());
            preparedStatement.setString(2,stu.getPhoneNum());
            preparedStatement.setInt(3,stu.getId());
            preparedStatement.executeUpdate();
            flag = true;
            con.close();
            preparedStatement.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return  flag ;
    }
}

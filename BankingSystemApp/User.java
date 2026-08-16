package BankingSystemApp;

import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.util.Scanner;

public class User {
    public Scanner sc ;
    public  Connection con ;


    public User(Scanner sc, Connection con){
        this.sc = sc;
        this.con = con ;

    }

    public void register (){
        sc.nextLine();

        System.out.println("Enter your Full Name : ");
        String name = sc.nextLine();
        System.out.println("Enter your email : ");
        String email = sc.nextLine();
        System.out.println("Enter your PIN : ");
        String pin = sc.nextLine();

        if (user_Exist(email)){
            System.out.println("User Already Exist . with this email Address  ");
            return;
        }
        String userAddedQuery = "INSERT INTO user(name , email, password) VALUES (?,?,?) " ;
        try{
            PreparedStatement preparedStatement =  con.prepareStatement(userAddedQuery);
            preparedStatement.setString(1,name);
            preparedStatement.setString(2,email);
            preparedStatement.setString(3,pin);
            int rowsAffected =  preparedStatement.executeUpdate();
            if (rowsAffected > 0){
                System.out.println("Registration Successfully");
            } else {
                System.out.println("Registration Failed ....");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }



    }
    public String login(){
        sc.nextLine();
        System.out.println("Enter your email : ");
        String email = sc.nextLine();
        System.out.println("Enter your PIN : ");
        String userAddedPin = sc.nextLine();

        String userFindQuery = "SELECT * FROM user WHERE email = ? AND password = ? ";
        try {
            PreparedStatement preparedStatement = con.prepareStatement(userFindQuery);
            preparedStatement.setString(1,email);
            preparedStatement.setString(2,userAddedPin);

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                return email;
            }else {
                return null;
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return null ;

    }
    public boolean user_Exist(String email){
            String userExistQuery = "SELECT * FROM user where email = ? " ;
            try {
                PreparedStatement preparedStatement = con.prepareStatement(userExistQuery);
                preparedStatement.setString(1,email);

                ResultSet resultSet = preparedStatement.executeQuery();
                return resultSet.next();
            }catch (SQLException e){
                e.printStackTrace();
            }

        return false ;
    }

}

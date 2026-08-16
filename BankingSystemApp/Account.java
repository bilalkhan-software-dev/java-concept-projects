package BankingSystemApp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Account {

    public Scanner sc ;
    public Connection con ;
    public Account(Scanner sc, Connection con ){
        this.sc = sc ;
        this.con = con ;
    }
    public long openAccountNumber(String email ){

            if (!checkAccountExist(email)) {
                sc.nextLine();
                System.out.println("Enter your Full Name : ");
                String name = sc.nextLine();
                System.out.println("Enter your Balance Amount : ");
                double balance = sc.nextDouble();
                sc.nextLine();
                System.out.println("Enter your PIN : ");
                String pin = sc.nextLine();

                try {
                    String accountAddedQuery = "INSERT INTO account (account_number, full_name, email, balance , security_pin) VALUE (?,?,?,?,?) ";
                    PreparedStatement preparedStatement = con.prepareStatement(accountAddedQuery);
                    long generatedAccountNumber = generateAccountNumber();
                    preparedStatement.setLong(1, generatedAccountNumber);
                    preparedStatement.setString(2, name);
                    preparedStatement.setString(3, email);
                    preparedStatement.setDouble(4, balance);
                    preparedStatement.setString(5, pin);

                    int rowsAffected = preparedStatement.executeUpdate();
                    if (rowsAffected > 0) {
                        return generatedAccountNumber;
                    } else {
                        throw new RuntimeException("Account Creation Failed ! ");
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        throw new RuntimeException("Account Already Exist ");
    }

    public long getAccountNumber(String email){

        try{
            String query = "SELECT account_number FROM account WHERE email = ? ";
            PreparedStatement preparedStatement = con.prepareStatement(query);
            preparedStatement.setString(1,email);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                return resultSet.getLong("account_number");
            }
        }catch (SQLException e){
            e.fillInStackTrace();
        }
        throw new RuntimeException("Account number Does Not Exist ");

    }


    private long generateAccountNumber(){
        try {
            String queryForGeneratingAccountNumber = "SELECT account_number FROM account ORDER BY account_number DESC LIMIT 1 " ;
            PreparedStatement preparedStatement = con.prepareStatement(queryForGeneratingAccountNumber);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                long lastAccountNumber = resultSet.getLong("account_number");
                return lastAccountNumber+1;
            } else {
              return 10000100;
            }
        }catch (SQLException e){
            e.fillInStackTrace();
        }
        return 10000100;
    }

    public boolean checkAccountExist(String email){
       String check = "SELECT account_number FROM account WHERE email = ? ";
       try {
           PreparedStatement preparedStatement = con.prepareStatement(check);
           preparedStatement.setString(1,email);
           ResultSet resultSet = preparedStatement.executeQuery();
           if (resultSet.next()){
               return true ;
           }else {
               return false ;
           }
       }catch (SQLException e){
           e.fillInStackTrace();
       }
        return false ;
    }

}

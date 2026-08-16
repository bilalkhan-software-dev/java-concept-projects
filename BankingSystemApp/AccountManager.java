package BankingSystemApp;

import javax.imageio.plugins.jpeg.JPEGImageReadParam;
import javax.xml.transform.Source;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class AccountManager {

    public Scanner sc;
    public Connection con;

    public AccountManager(Scanner sc, Connection connection) {
        this.sc = sc;
        this.con = connection;
    }


    public void withDrawMoney(long accountNumber) {
        sc.nextLine();
        System.out.println("Enter amount : ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter PIN : ");
        String pin = sc.nextLine();
        try {
            if (accountNumber != 0) {
                con.setAutoCommit(false);
                String withDrawQuery = "SELECT * FROM account WHERE account_number = ? AND security_pin = ? ";
                PreparedStatement preparedStatement = con.prepareStatement(withDrawQuery);
                preparedStatement.setLong(1, accountNumber);
                preparedStatement.setString(2, pin);
                ResultSet resultSet = preparedStatement.executeQuery();
                if (resultSet.next()) {
                    double currentBalance = resultSet.getDouble("balance");

                    if (amount <= currentBalance) {
                        String withDrawQuery2 = "UPDATE account SET balance = balance - ? WHERE account_number = ? ";
                        PreparedStatement preparedStatement1 = con.prepareStatement(withDrawQuery2);
                        preparedStatement1.setDouble(1, amount);
                        preparedStatement1.setLong(2, accountNumber);
                        int rowsAffected = preparedStatement.executeUpdate();
                        if (rowsAffected > 0) {
                            System.out.println("Rs:" + amount + " Successfully with-draw");
                            con.commit();
                        } else {
                            System.out.println("With-Draw Failed !");
                            con.rollback();
                        }
                        con.setAutoCommit(true);

                    } else {
                        System.out.println("Insufficient Balance  !");
                    }
                } else {
                    System.out.println("Invalid Security PIN ");
                }
            }   else {
                System.out.println("You don't Have Bank Account For With-Draw Money");
            }
            con.setAutoCommit(true);
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void creditMoney(long accountNumber) {
        sc.nextLine();
        System.out.println("Enter Credit Money Amount  : ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter PIN  : ");
        String security_pin = sc.nextLine();
        String query = "SElECT * FROM account WHERE account_number = ? AND PIN = ? ";
        try {
            con.setAutoCommit(false);
            if (accountNumber!=0) {
                PreparedStatement preparedStatement = con.prepareStatement(query);
                preparedStatement.setLong(1, accountNumber);
                preparedStatement.setString(2, security_pin);
                ResultSet resultSet = preparedStatement.executeQuery();

                if (resultSet.next()) {
                    double currentBalance = resultSet.getDouble("balance");
                    String creditMoneyQuery = "UPDATE account SET  balance = balance + ?   WHERE account_number = ? ";
                    PreparedStatement preparedStatement1 = con.prepareStatement(creditMoneyQuery);
                    preparedStatement1.setDouble(1, amount);
                    preparedStatement1.setLong(2,accountNumber);
                    int rowsAffected = preparedStatement1.executeUpdate();
                    if (rowsAffected > 0) {
                        System.out.println("Rs:" + amount + " Credit Successfully ");
                        con.commit();
                    } else {
                        System.out.println("Credit Money Failed ! ");
                        con.rollback();
                    }
                    con.setAutoCommit(true);
                } else {
                    System.out.println("Invalid Security PIN ");
                }
            }else {
                System.out.println("You don't Have a Bank Account for Credit Money");
            }
            con.setAutoCommit(true);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void transferMoney(long senderAccountNumber) {
        sc.nextLine();
        System.out.println("Enter Receiver Account Number : ");
        long receiverAccountNumber = sc.nextLong();

        System.out.println("Enter Amount : ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter PIN : ");
        String security_pin = sc.nextLine();

        String Query = "SELECT * FROM account WHERE account_number + ? AND security_pin = ? " ;
        try{
            con.setAutoCommit(false);
            if (senderAccountNumber != 0 && receiverAccountNumber != 0) {
                PreparedStatement VerifyUser = con.prepareStatement(Query);


                VerifyUser.setLong(1, senderAccountNumber);
                VerifyUser.setString(2, security_pin);
                ResultSet resultSet = VerifyUser.executeQuery();

                if (resultSet.next()){
                    double currentBalance = resultSet.getDouble("balance");
                    if (amount<=currentBalance){
                        String withDrawQuery = "UPDATE account SET balance = balance - ? WHERE account_number = ? ";
                        String creditQuery = "UPDATE account SET balance = balance + ? WHERE account_number = ?";
                        PreparedStatement preparedStatement = con.prepareStatement(withDrawQuery);
                        PreparedStatement preparedStatement1 = con.prepareStatement(creditQuery);

                        preparedStatement.setDouble(1,amount);
                        preparedStatement.setLong(2,senderAccountNumber);

                        preparedStatement1.setDouble(1,amount);
                        preparedStatement1.setLong(2,receiverAccountNumber);

                        int rowAffectedWithdraw = preparedStatement.executeUpdate();
                        int rowsAffectedCredit = preparedStatement1.executeUpdate();
                        if (rowAffectedWithdraw > 0 && rowsAffectedCredit > 0){

                            System.out.println("Transaction Successfully ");
                            con.commit();

                        }else {
                            System.out.println("Transaction Failed !");
                            con.rollback();
                        }
                        con.setAutoCommit(true);
                    }else {
                        System.out.println("Insufficient Balance : " );
                        System.out.println("Current Balance = " + currentBalance);
                    }
                }else {
                    System.out.println("Invalid Security PIN !");
                }

            }else {
                System.out.println("Sender And Receiver Must Have A Bank Account For Transaction Of money ");
            }
                con.setAutoCommit(true);
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void getBalance(long accountNumber) {
        try {
            String query = "SELECT balance FROM account WHERE account_number = ?  ";
            PreparedStatement preparedStatement = con.prepareStatement(query);
            preparedStatement.setLong(1, accountNumber);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                double total_balance = resultSet.getDouble("balance");
                System.out.println("Total Balance  : " + total_balance);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

package BankingSystemApp;

import java.sql.Connection;
import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        System.out.println(" ===================== WELCOME TO BANKING MANAGEMENT SYSTEM APP ================= ");
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = ConnectionProvider.createC();
            User user = new User(sc, con);
            Account account = new Account(sc, con);
            AccountManager accountManager = new AccountManager(sc, con);

            String email;
            long accountNumber;

            while (true) {
                System.out.println("1.Register Account ");
                System.out.println("2.Login ");
                System.out.println("3.Exit");
                int choice = sc.nextInt();
                if (choice == 1) {
                    user.register();
                    break;
                } else if (choice == 2) {
                    email = user.login();
                    if (email != null) {
                        System.out.println();
                        System.out.println("=======--- User logged in Successfully ---======");
                        System.out.println();
                        if (!account.checkAccountExist(email)) {
                            System.out.println("1.Create a New Bank Account ");
                            System.out.println("2.Exit");
                            if (sc.nextInt() == 1) {
                                accountNumber = account.openAccountNumber(email);
                                System.out.println("Account Created Successfully ");
                                System.out.println("Your Account number is : " + accountNumber);
                            } else {
                                break;
                            }
                        }
                        int choiceForAccountManager = 0;

                        while (choiceForAccountManager!=5) {

                            accountNumber = account.getAccountNumber(email);
                            System.out.println("1.WithDraw Money");
                            System.out.println("2.Credit Money");
                            System.out.println("3.Transfer Money ");
                            System.out.println("4.Check Balance");
                            System.out.println("5.Log Out");
                            choiceForAccountManager = sc.nextInt();
                            switch (choiceForAccountManager) {
                                case 1:
                                    accountManager.withDrawMoney(accountNumber);
                                    break;
                                case 2:
                                    accountManager.creditMoney(accountNumber);
                                    break;
                                case 3:
                                    accountManager.transferMoney(accountNumber);
                                    break;
                                case 4:
                                    accountManager.getBalance(accountNumber);
                                    break;
                                case 5:
                                    break;
                                default:
                                    System.out.println("Enter Valid Choice 1 to 5 ");
                                    break;
                            }
                        }
                    }
                    else {
                        System.out.println("===============   Login Failed ! ============ ");
                        System.out.println("===============   Incorrect email or password  ============== ");
                    }
                } else {
                    System.out.println("Exiting");
                    return;
                } // main while if-else end
            } // main while loop end here
        } catch (Exception e) {
            e.printStackTrace();
        }// Exception handling end here
        System.out.println("===================== THANKS FOR USING THIS APP ======================");
    }
}

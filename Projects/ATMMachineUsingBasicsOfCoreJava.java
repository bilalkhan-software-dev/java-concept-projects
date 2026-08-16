package Projects;

import java.util.Scanner;


class ATM {
    private float balance;
    private int PIN = 786;

    public void DepositMoney(){
            System.out.println("Enter the amount ");
            Scanner sc = new Scanner(System.in);
            float deposit = sc.nextFloat();
            balance = balance + deposit;
            System.out.println("Amount deposit Successfully ");
            menu();
        }

    public void WithDrawlMoney(){
        System.out.println("Enter the amount ");
        Scanner sc = new Scanner(System.in);
        float saveMoney = sc.nextFloat();
        if (saveMoney > balance){
            System.out.println("Insufficient Balance " +  "\n Your Balance is : " +  this.balance  );
        }else {
            balance = balance - saveMoney ;
            System.out.println(balance);
            System.out.println("Money withDrawl Successfully " + " only " + this.balance + " left ");
        }
        menu();
    }
    public void checkAccountBalance(){
        System.out.println("Your Balance is :" + balance);
        menu();
    }
    public void checkPIN() {
        System.out.println("Enter your PIN : ");
        Scanner input = new Scanner(System.in);
        int inputCheckPIN = input.nextInt();
        if (inputCheckPIN == this.PIN) {
            System.out.println("Your PIN is Correct");
            menu();
        } else {
            System.out.println("Incorrect PIN ..");
            menu();
        }
    }
    public void menu(){
        System.out.println("1. Check Account Balance : ");
        System.out.println("2. With Drawl Money   ");
        System.out.println("3. Deposit Money  ");
        System.out.println("4. Exit  ");
        Scanner sc = new Scanner(System.in);
        int opt = sc.nextInt();
        switch (opt){
            case 1 :
                checkAccountBalance();
        break;
            case 2:
                WithDrawlMoney();
                break;
            case 3:
                DepositMoney();
                break;
            case 4 :
                System.exit(0);
                break;
            default:
                System.out.println("Enter a valid choice ! ");
        }
        System.out.println("Thanks for using the ATM machine program ");
    }
}
public class ATMMachineUsingBasicsOfCoreJava {
    public static void main(String[] args) {
        ATM obj = new ATM();
       try {
           obj.checkPIN();
       }catch (Exception e) {
           System.out.println("Please enter valid number not String ");
       }
    }
}

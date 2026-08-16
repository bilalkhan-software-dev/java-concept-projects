package LEARNING;

import java.util.Scanner;

public class method {
     /// FUNCTION METHOD FOR DISPLAY 2-D MATRIX
    static void forNotRepeat (int rows , int columns, int [][] arr) {
        int result ;
        Scanner sc = new Scanner(System.in);
        for (int i=0; i< arr.length; i++){
            for (int j=0; j<arr[i].length; j++){
                arr[i][j] = sc.nextInt();
                result = arr[i][j];
            }
        }
       System.out.println("This is your matrix ");
        for (int i=0; i<rows; i++){
            for (int j=0; j<columns; j++){
               System.out.print(arr[i][j] + " ");
          }
            System.out.println();
        }
   }
     public static void factorial(int n){
         int factorial = 1 ;
         if(n<0){
             System.out.println("Your numbers is Invalid ! \n Please enter positive number ");
             return ;}
         for (int i=n; i>=1; i--){
             factorial = factorial * i;
         }
         System.out.printf("The factorial of %d is  %d " , n , factorial);
         return ;
     }

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.println("Entre rows and column no respectively ");
        System.out.print("Enter rows no for matrix 1 : ");
       int rows1 =sc.nextInt();
        System.out.print("Enter columns no  for matrix :  ");
         int columns1 = sc.nextInt();
        System.out.print("Enter rows  no for matrix 2 : ");
            int rows2 = sc.nextInt();
        System.out.print("Enter columns no for matrix 2 : ");
                int columns2 = sc.nextInt();
            int [][] matrices1 =new int[rows1][columns1];
            int [][] matrices2 = new int[rows2][columns2];
            if (rows1==rows2 && columns1==columns2){
                forNotRepeat(rows1,columns1,matrices1);      /// calling function ///
                forNotRepeat(rows2,columns2,matrices2);     ///  calling function ///
            }
            else {
                System.out.println("Please ! \n Enter  same rows and columns no for both matrices ");
            }


        //                   ==> problem
        //   Write a program to enter the numbers till the user wants and at the end
        //   it should display the count of positive, negative and zeros entered

           int positiveNumber =0 ;int  negativeNumbers =0; int  zeros = 0;
            System.out.println("Entre 1 to continue and 0 for stop ");
           int input = sc.nextInt();
           while (input==1){
               System.out.print("Enter your numbers : ");
               int numbers = sc.nextInt();
               if (numbers>0){
                   positiveNumber++;
               } else if (numbers<0) {
                   negativeNumbers++;
               }else {
                   zeros++;
               }
               System.out.println("Enter 1 for stop and 0 for stop !");
               input  = sc.nextInt();
           }
           System.out.println("Positive numbers you entered total is : " + positiveNumber);
           System.out.println("Negative numbers you entered total is : " + negativeNumbers);
           System.out.println("Null values you entered total is : " + zeros);


        //       ==> print factorial
        System.out.print("Enter your number : ");
        int numbersOf_factorial = sc.nextInt();
         factorial(numbersOf_factorial) ;



    }
        }




package LEARNING;

import java.util.Scanner;
// A Recursion needed ?
// Ans :-
//     A Recursion is a function in java  that can call itself
    //   its properties :-
//  1--> main function se kya pass kre
//  2--> base condition kya rek_he
//  3--> lam ham_e kya krn_a hai
// (int n) single arguments for nth term
// (int n, int m .... arr) multiple arguments for sequences from 1 to nth term
public class recursion {
    public static int recursionBestExampleIsFactorial(int n){
        if (n==0 || n==1){
            return 1;
        }
        else {
            return n * recursionBestExampleIsFactorial(n-1);  // calling its own itself
        }                                                       // it's called recursion
    }
    public static void findingFactorialLoop(int n){
        int factorial = 1;
        if (n<0){
            System.out.println("invalid number ! \t\n Please entre positive numbers .");
            return  ;
        }
        for (int i=n; i>=1; i--){
            factorial*= i;
        }
        System.out.println("the fact. is " + factorial);
        return ;
    }

     public static void pattern1to5Rec(int n){
        Scanner sc = new Scanner(System.in);
    if (n==6){
        return ;
    }
        System.out.println(n);
        pattern1to5Rec(n+1);
    }

    public static void pattern5to1Rec(int n){
    if (n==0){
        return ;
    }
        System.out.println(n);
        pattern5to1Rec(n-1);
    }

    public static void sumRec(int i ,int n ,int  sum){
        if (i==n){
            sum+=i;
            System.out.println("Sum is : " + sum);
            return;
        }
        sum+=i;
        sumRec(i+1,n,sum);
    }
    public static int sumRecFornthTerm(int n){
        if (n<0){
            System.out.println("please enter positive integer ");
        } else if (n==1) {
            return 1;
        }
        return n+sumRecFornthTerm(n-1);
    }


    public static int fibonacciRec1stMethodFornthTerm(int n){
        if (n==1 || n==2){
            return n-1;
        }
else {
    return fibonacciRec1stMethodFornthTerm(n-1)+fibonacciRec1stMethodFornthTerm(n-2);
        }
    }

    public static void fibonacciRec2ndMethod(int a , int b , int n){
        if (n==0){
            return ;
        }
    int c = a+b;
        System.out.print(c+",");
        fibonacciRec2ndMethod(b,c,n-1);
    }

    public static int calPower(int x, int n){
        if (n==0){
            return 1;
        } else if (x==0) {
            return 0;
        }
        int m = calPower(x, n-1);
        return x*m;
    }

    public static int  calPowerStackHeightLogN(int x , int n) {
        if (n == 0) {      // same as calPower but difference is stack height log n
            return 1;
        } else if (x == 0) {
            return 0;
        }
        if (n%2==0) {
            return calPowerStackHeightLogN(x, n / 2) * calPowerStackHeightLogN(x, n / 2);
        }
        else {
            return calPowerStackHeightLogN(x, n/2) * calPowerStackHeightLogN(x,n/2) *x ;
        }
    }




    public static void main(String[] args) {
        System.out.println("What is Recursion ? \n \"A recursion is a function in java that can call itself\" \n It can replaced loop by using formulas and some logics");
        Scanner sc = new Scanner(System.in);

//
//        System.out.println("1st method to find factorial using recursion  ");
//        System.out.print("Entre number : ");
//        int number = sc.nextInt();
//        System.out.println("the factorial of number is : " + recursionBestExampleIsFactorial(number));
//        System.out.println("2nd method to find factorial using loop  ");
//        int m = sc.nextInt();
//        findingFactorialLoop(m);
//
//
//        int n = 1;
//        pattern1to5Rec(n);
//
//        int n1 = 5;
//        pattern5to1Rec(n1);
//

//        System.out.print("Enter Starting number : ");
//        int startingPoint = sc.nextInt();
//        System.out.print("Entre ending number :  ");
//        int endingPoint = sc.nextInt();
//        int sum = 0 ;
//        sumRec(startingPoint,endingPoint,sum);
//
//        System.out.println("Finding sum of nth term ");
//        int n3 = sc.nextInt();f
//        System.out.println(sumRecFornthTerm(n3));


        System.out.println("Problem --> find nth term of the fibonacci \n Enter nth number ");
        int n= sc.nextInt(); ;
        System.out.println(fibonacciRec1stMethodFornthTerm(n));

//        System.out.println("Enter start number ");
//        int a= sc.nextInt();
//        System.out.println("Enter 2 number ");
//        int b=sc.nextInt();
//        System.out.println("Entre the  end number of fibonacci sequence");
//        int n1= sc.nextInt();
//        System.out.print(a+",");
//        System.out.print(b+",");
//        fibonacciRec2ndMethod(a,b,n1-2);


//        System.out.print("Enter number  : ");
//        int number = sc.nextInt();
//        System.out.print("Enter power number : ");
//        int numberPower = sc.nextInt();
//        System.out.format("The power of %d is %d times is %d\n",number,numberPower,calPower(number,numberPower));
//
//        System.out.println(calPowerStackHeightLogN(2,5));





    }
}

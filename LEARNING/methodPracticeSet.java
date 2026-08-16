package LEARNING;

import java.util.Scanner;

public class methodPracticeSet {
    public static int  sumRecMethod(int n ){
        if (n==1){
            return 1;
        }
        else {
            return n+sumRecMethod(n-1);   //using recursion method and write formula
        }

    }

    public static void pattern1(int n){
        for (int i=0; i<n; i++){
            for (int j=0; j<i+1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void pattern2(int n){

        for (int i=n; i>0; i--){
            for (int j=0;  j<=i-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public  static void table (int n){
        for (int i=1; i<=10; i++){
            System.out.format(" %d  X  %d  =  %d\n" ,n,i,n*i);
        }
        return ;
    }

    public static double  averageVarags( int ...arr){
        int n = arr.length;
        int sum = 0 ;
        for(int i : arr){
            sum = sum + i;
        }
            return (float)sum/n;
    }

    public static int  fibonacciRecursion(int n){
        if (n==1 || n==2) {     //  fibonacci series == 0,1,1,2,3,5,8,13.....
            return n-1;
        }
        else {
            return  fibonacciRecursion(n-1) + fibonacciRecursion(n-2) ;
        }
    }




    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

            System.out.println("\t1st problem print sum of nat. nos. ");
            System.out.println("Entre range of natural number so that i will calculate its sum for you : " );
        int numbers = sc.nextInt();
            System.out.format("The sum of first %d natural numbers  is  %d \n",numbers,sumRecMethod(numbers));

            System.out.println("\t2nd problem print pattern ");
            System.out.println("Entre range of your pattern : " );
        int numbers1 = sc.nextShort();
            pattern1(numbers1);

            System.out.println("\t3rd problem  print reverse of above pattern  ");
            System.out.println("Enter range of your pattern : " );
        int numbers2 = sc.nextInt();
            pattern2(numbers2);

            System.out.println("\tProblem 4 --> print a table ");
            System.out.print("Enter table no :  ");
        int number3 = sc.nextInt();
            table(number3);


            System.out.println("\tProblem 5 --> print average  ");
            System.out.println("How many numbers do yu wanna return to its average starting and ending numbers  ");
        int numbers4 = sc.nextInt();
            System.out.println("Enter your numbers ");
        int [] arr = new int[numbers4];
        for (int i=0; i<numbers4; i++){
            arr[i] = sc.nextInt();
        }
            System.out.println("The average of numbers is  : " +averageVarags(arr));


            System.out.println("\t Problem 6 --> print  nth term of fibonacci series ");
            System.out.print("Enter n number of your fibonacci series : ");
        int numbers5 = sc.nextInt();
            System.out.println(fibonacciRecursion(numbers5));




    }
}

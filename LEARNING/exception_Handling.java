package LEARNING;

import java.util.Scanner;

public class exception_Handling {
    public static void main(String[] args) {
//         Try Catch Block in java
//          is used for  compile time error
        Scanner input = new Scanner(System.in);


        System.out.println("Entre number  : " );
        int n = input.nextInt();
        System.out.println("Entre number : ");
        int m = input.nextInt();
//        Fix thread or program crash by try catch block
        try {
            System.out.println("The division of two number is : " + n / m);
        }
        catch (ArithmeticException e){
            System.out.println("Error found  bcz number is divisible by 0 ");
            System.out.println(e);
        }

//        ==> Specific Handling in arrayList    -->>> Multiple catch and one try block

        int [] array = new int[3];
        array[0] = 23;
        array[1] = 1;
        array[2] = 21;
        System.out.print("Entre index no : ");
//        Fixing ArrayIndexOutOfBound by try-catch Block
        int arrayIndex = input.nextInt();
        System.out.print("Entre number : ");
        int number = input.nextInt();
        try {
            System.out.println("The index of Array is divide by your number is : " + array[arrayIndex] / number);
            System.out.println("The index number divide is : " + array[arrayIndex]);
        }
        catch (ArrayIndexOutOfBoundsException e ){
            System.out.println("Your entre array is not available ");
            System.out.println(e);
        }
        catch (ArithmeticException e){
            System.out.println("0 is not divisible by any number ");
            System.out.println(e);
        }
        catch (Exception f){
            System.out.println(f);
        }
//        Nested try-catch in java
         float [] arr = {3f, 4f, 6f, 76f, 4f};
        System.out.println("Your entre array index is divide by your entered number ");
        System.out.print("Entre your array index number : ");
        int  arrIndex = input.nextInt();
        System.out.print("Entre number : ");
        int number1 = input.nextInt();
        try {
            System.out.println("The index number divide is : " + arr[arrIndex]);
            try {
                System.out.println("The index of Array is divide by your number is : " + arr[arrIndex] / number1);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Your array index size is not exist in level 1");
            }
        }
        catch (Exception e) {
                System.out.println("This is Exception found  in level 2 plz fix this error : " + e);
        }
    }
}



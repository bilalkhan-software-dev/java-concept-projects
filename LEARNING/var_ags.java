package LEARNING;

import java.util.Scanner;

public class var_ags {
    public static int  exOfVarags(int ...arr){            //  varAgs uses this method that
        int sum = 0;                        // Syntax     //  (data_type ... identifies ){}
        for (int i : arr){
            sum += i;
        }
        return sum ;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter range of your numbers ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter numbers :  ");
       for (int i=0; i<n; i++) {
            arr[i] = sc.nextInt();
       }
        System.out.println("The sum of numbers is ; " + exOfVarags(arr));


    }
}

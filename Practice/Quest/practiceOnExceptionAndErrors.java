package Practice.Quest;

import java.util.Scanner;

public class practiceOnExceptionAndErrors {
    public static void main(String[] args) {
//         Problem 1
//        int a =10 ;
//        int b = 10 ;
//        try {
//            int c = a/b;
//            System.out.println("HaHa");
//        }catch (ArithmeticException e){
//            System.out.println("HeHe");
//        }

//        Problem 2
        Scanner sc = new Scanner(System.in);
        int [] arr = {1,3,4,5,7};
        boolean continueInput  = true ;
        int i = 0;
        while (continueInput && i<5) {
            try {
                int a = sc.nextInt();
                System.out.println("you enter correct index of array " + "\n" + "This is your value of index : " + arr[a]);
                break;
            } catch (Exception e) {
                System.out.println("Entre invalid ");
                i++;
            }
        }

    }
}

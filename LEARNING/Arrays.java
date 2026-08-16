package LEARNING;
import java.util.Scanner;

public class Arrays {
    public static void main(String[] args) {
        // important point of array
        //    if you know value present in the array

     /**
        Scanner sc = new Scanner(System.in);
        System.out.print(" Enter your index size : \t ");  // taking size of input from the user
        int arr_num = sc.nextInt();
        int [] arrays =  new int[arr_num];
        // input
        System.out.println(" Entre your numbers : ");
        for (int i=0; i<=arr_num; i++ ) {
            arrays[i] = sc.nextInt();
            if (arrays[i]>=2147483647 ) {
                System.out.println("its number is high its cannot be printed .");
            }
        }
        // for output
        System.out.println(" This is your output according to your data : ");
        for (int i = 0; i<arrays.length; i++) {
            System.out.print(arrays[i] + "\t");
        }
        // loop end here
        **/

        //         |==> <==| Practice on arrays |<== ==>|
        //         |==> <== |Practice on arrays |<== ==>|

        /**
        float[] arr_5 =  {1.0f, 2.0f, 3.0f, 4.0f, 5.0f};
        float sum = 0;
        // -->         <| 1st  method |>
        for (float element  : arr_5) {
            System.out.println("This is the value : " + element);
            sum += element;
        }
        System.out.println("This is the sum of value : " + sum);

         //  -->       <|  2nd method   |>
        for (float i=0; i<=arr_5.length; i++) {

            sum += i;
            System.out.println("This is the value : " + i);
        }
        System.out.println(sum);
        **/
             //Problem 3
        /**
        Scanner sc = new Scanner(System.in);
        int arr = sc.nextInt();
        int  [] arr_num = new int[arr];
        for (int i = 0; i< arr; i++){
             arr_num [i] = sc.nextInt();
        }
        for (int i= arr_num.length-1; i>=0; i--){
            System.out.println("This is reverse of arrays numbers: " + arr_num[i]);
        }
        ***/

              //      Problem

        /**
        Scanner input = new Scanner(System.in);
        System.out.print("How many students you have in your class :  ");
        int no = input.nextInt();
        // for input from the user
        System.out.println(" You entered no : " + no);
        input.nextLine(); // for adding new line
        StringBuilder [] names  = new StringBuilder[no];
        for (int counter = 0; counter<no; counter++){
            System.out.println("Write name of  student present in the class : " + (counter+1));
            names [counter] = new StringBuilder( input.nextLine());// for index value stored by the user
           //  sc.skip(System.lineSeparator());
        }
        input.close(); // Scanner class end here
        // for output +
        for (StringBuilder counter : names) {
            System.out.println( "The student name are : " + counter.append(" Khan "));
        }
            **/


          // ==> for minimum value in a arrays
        /**
        System.out.println("This is for minimum value ! ");
        Scanner input = new Scanner(System.in);
        System.out.print("how many numbers do you wanna return :  ");
        int no = input.nextInt();
        int [] value = new int[no];
        for (int i=0; i<no; i++){ // for input
            value[i] = input.nextInt();
        }
        input.close();
        int min = Integer.MAX_VALUE;
        for (int element : value) {         // for output
              System.out.println(" This numbers : " + element);
            if (element < min) {
                min = element;  // when element  have its minimum value then this logic store in min value
            }
        }
        System.out.println("This is minimum  : " + min);

        // ==>  for maximum value
        System.out.println("This is for finding maximum number ! ");
        System.out.print("Entre length of number :  " );
        int n_o = input.nextInt();
        int [] arr_value = new int[n_o];
        for (int i=0; i<n_o; i++){  // for taking input from the user
            arr_value[i] = input.nextInt();
       }
        int max = Integer.MIN_VALUE;
        for (int element : arr_value) {
            if (element > max) {
                max = element;
            }
        }
        System.out.println("This is maximum number in arrays : " + max);

         **/
             // reversing single  every word in characters not for array


        /**
       Scanner sc  = new Scanner(System.in);
    //    int n;
     //   n = sc.nextInt();

        StringBuilder  sb = new StringBuilder("bilal");
        for (int i=0; i<sb.length()/2; i++){
            int first_value = i;
            int last_value = sb.length()-1-i;

            char first_valueChar  = sb.charAt(first_value);
            char last_valueChar   = sb.charAt(last_value);

            sb.setCharAt(first_value, last_valueChar);
            sb.setCharAt(last_value, first_valueChar);
        }
        System.out.println(sb);
         **/

        // Practice if is in array --> if value present in the array show true otherwise false
        /**
        Scanner sc = new Scanner(System.in);
        System.out.println(" \t \"Thanks for taking entrance test of BK_QA organization !\" \t");
      //  int index_range = sc.nextInt();
        int [] array = {1,2,60,79,89,79,66,88,6};
       // for (int i=0; i<index_range; i++){
       //     array [i] = sc.nextInt();
       // }
        boolean isInArray = false ;
        System.out.print(" Entre your roll no : ");
        int finding_num = sc.nextInt();
        for (int element : array){
            if (finding_num == element){
                isInArray = true ;
                break;
            }
        }
        if (isInArray){
            System.out.println("you are selected ! congrats");
        }
        else{
            System.out.println("you are not selected ! try next time ");
        }
         **/
        
        //

















    }
}

package DsaArrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayPractice {
    void printSumOfArray(){
        int [] sumArrayNum = {1,3,353,2};
        int sum = 0;
        for (int j : sumArrayNum) {
            sum += j;
        }
        System.out.printf("Sum is : %d " , sum);
    }
    void findMaximum(){
        int [] maxArrayNum = {1,-1,242,4,21,4,0,29};
        int max = Integer.MIN_VALUE;
        for (int j : maxArrayNum) {
            if (j > max) {
                max = j;
            }
        }
        System.out.printf("Max numbers in array : %d" , max);
    }
    void findMinimum(){
        int [] minArrayNum = {1,0,-1,7,-199,100,3132};
        int min = Integer.MAX_VALUE;
        for (int i=minArrayNum.length-1; i>0; i--){
            if(minArrayNum[i] < min){
                min = minArrayNum[i];
            }
        }
        System.out.printf("Minimum value is : %d " , min );
    }
    void printIndexOfElementIfPresentElsePrintK(){
        Scanner input = new Scanner(System.in);
        int [] arrayNum = {1,2,32,0,43,2,3,444};
        int returnAns = -1;
        int valueInputToPresent = input.nextInt();
        for (int i=0; i<arrayNum.length; i++) {
            if (arrayNum[i] == valueInputToPresent) {
                returnAns = i;
            }
        }
        if (returnAns == -1){
            System.out.println("Not found ");
        }else {
            System.out.printf("Value %d  is found at index  %d "  ,valueInputToPresent, returnAns);
        }
    }
    void howManyTimesTheValueIsPresent(){
        int [] a = {1,2,3,42,42,42,2};
        int count = 0;
        int x = 3;
        for (int i=0; i<a.length; i++){
            if(a[i] == x){
                count ++ ;
            }
        }
        System.out.println("The given value " + count +  "times present in the array");
    }
    static  int lastOccurrence(int [] arr, int value){
        int lastIndex = -1;
        for (int i=0; i<arr.length; i++){
            if (arr[i] == value){
                lastIndex = i;
            }
        }
        return  lastIndex;
    }

    static void checkArraySortedOrNot(int [] arr){
        boolean check = true;
        for (int i=1; i<arr.length; i++) {
            if (arr[i] < arr[i-1]) {
                check = false;
                break;
            }
        }
        if (!check){
            System.out.println("The array is not sorted" );
        }else {
            System.out.println("The array is  sorted ");
        }
    }

    static int strictlyGreaterValue(int [] arr , int x){
        int count  = 0 ;
        for (int i=0; i<arr.length; i++){
            if (arr[i] > x){
                count++;
            }
        }
        return count;
    }

    static int[] smallestAndLargestElement (int[] arr ){
        Arrays.sort(arr);
        return new int[]{arr[0], arr[arr.length - 1]};
    }

    static void findKthSmallestAndLargest (int[] arr, int k) {
        if (k<1 || k>100){
            System.out.println("Enter invalid number ");
        }
            Arrays.sort(arr);
            int n = arr.length;
        System.out.println("Kth largest element : " + arr[n-1] + "\n" + "Kth smallest element : " + arr[k-1]);
    }
    public static void main(String[] args) {
        long start  = System.currentTimeMillis();
        ArrayPractice problemSolution = new ArrayPractice();
        // ==1
//        problemSolution.printSumOfArray();
        // ==2
//        problemSolution.findMaximum();
        // ==3
//        problemSolution.findMinimum();
        // ==4
//        problemSolution.printIndexOfElementIfPresentElsePrintK();
        // ==5
//        problemSolution.howManyTimesTheValueIsPresent();
        // ==6
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of the array ");
        int indexSize  = sc.nextInt();
        int [] arr = new int[indexSize];
        System.out.println("Enter number ");
        for (int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter value to count ");
        int x = sc.nextInt();
//        System.out.println("Last occurrence at index :  "  + lastOccurrence(arr, x));

        // ==7
//        System.out.println("The given value is  " + strictlyGreaterValue(arr, x) + " times greater than your entered number");

        // ==8
//        checkArraySortedOrNot(arr);

        //  ==9
//        int [] ans = smallestAndLargestElement(arr);
//        System.out.println("Smallest : " + ans[0]);
//        System.out.println("Largest : " + ans[1]);

        findKthSmallestAndLargest(arr, x);
        long   duration  = System.currentTimeMillis() - start;
        System.out.printf("Took %d ms %n", duration);


    }
}

package DsaArrays;

import java.util.Scanner;

public class prefixSumApproachArrayProblem {
    static int[] prefixSumStoreInNewArray(int[] arr){
        int n = arr.length;
        int[] pref = new int[n];
        pref[0] = arr[0];

        for (int i=1; i<n; i++){
            pref[i] = pref[i-1] + arr[i];
        }
        return pref;
    }

    static int[] prefixSumWithoutStoreInNewArray (int[] arr){
        int n = arr.length;
        for (int i=1; i<n ;i++){
            arr[i] = arr[i-1] + arr[i]; // arr[i] is 1 = arr[0] + arr[i] -> 1
        }
        return arr;
    }

    static int totalSumOfTheArray(int[] arr){
        int n = arr.length;
        int sum = 0 ;
        for (int i=0; i<n; i++){
            sum += arr[i];
        }
        return sum;
    }static boolean checkPrefixAndSuffixEqualOrNot(int[] arr){
        int n =arr.length;
        int prefix = 0;
        int totalSum = totalSumOfTheArray(arr);
        for (int i=0; i<n; i++){
            prefix += arr[i];
            int suffix = totalSum - prefix;
            if (prefix == suffix){
                return true;
            }
        }
        return false;
    }static void printArrayZerothIndexBased (int[] arr){
        for (int i : arr){
            System.out.print(i + " ");
        }
        System.out.println();
    }



    static void printArray (int[] array){
       int n = array.length-1;
       for (int i=1; i<=n; i++){
           System.out.print(array[i] + " ");
       }
        System.out.println();
    }



    public static void main(String[] args) {
        Scanner input  = new Scanner(System.in);

        System.out.println("Enter index size ");
        int index = input.nextInt();

        System.out.println("Enter : " + index + " numbers" );
        int[] arr = new int[index+1];
        for (int i=1; i<=index; i++) {
            arr[i] = input.nextInt();
        }
        System.out.println("Original array");
        printArray(arr);  // when using oneIndex Based array
        System.out.println("\tProgram \t");
        System.out.println("\tOne Indexes prefix sum with starting to ending point");
        System.out.println("How many times you want to searched in the array ");
        int queSearch = input.nextInt();
        int[] prefSearch = prefixSumWithoutStoreInNewArray(arr);

        while (queSearch-- >0){
            System.out.println("Enter starting point");
            int start  = input.nextInt();
            System.out.println("Enter ending point");
            int end  = input.nextInt();
            if (end<=index) {
                int ans = prefSearch[end] - prefSearch[start - 1];
                System.out.println("Sum is : " + ans);
            }else {
                System.out.println("Ending point must be less than index size");
            }
        }


        // Zero index based array question
        System.out.println("Enter index size ");
        int index1 = input.nextInt();

        System.out.println("Enter : " + index1 + " numbers" );
        int[] arr1 = new int[index1];
        for (int i=0; i<index1; i++) {
            arr1[i] = input.nextInt();
        }
        System.out.println("Original array");
            printArrayZerothIndexBased(arr1);

        System.out.println("Checking PreFix and Suffix Equal or Not\n");
        System.out.println("Checking : " + checkPrefixAndSuffixEqualOrNot(arr1));




        System.out.println("Prefix sum (With store it in new Array)");
        int[] prefixArr = prefixSumStoreInNewArray(arr1);
        printArrayZerothIndexBased(prefixArr);

        System.out.println("Prefix Sum Without making a new Array ");
        int[] prefixAns = prefixSumWithoutStoreInNewArray(arr1);
        printArrayZerothIndexBased(prefixAns);


    }
}

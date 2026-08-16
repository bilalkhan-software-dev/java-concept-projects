package DsaArrays;

import java.util.Scanner;

class queryQuestion{
    static int[] convertArrayIntoFrequentArray(int[] arr){
        int[] freq = new int[1000001];
        for (int j : arr) {
            freq[j]++;
        }
        return freq;
    }
}
public class someAdvanceArrayQuest {
    static void swappingValues(int a, int b){
        System.out.println("Original values before swapping");
        System.out.println("a : " + a);
        System.out.println("b : " + b);
         int temp = a;
         a = b ;
         b = temp;
        System.out.println("Values after swapping ");
        System.out.println("a : " + a );
        System.out.println("b : " + b );
    }   static void swappingUsingSumAndDifference (int a, int b){
        System.out.println("\n");
        a = a+b; // a : 12
        b = a-b; // b : 12-3 = 9  -> b is swapped  (9)
        a = a-b; // 12 - 9 = 3  -> 'a' is swapped   (3)
        System.out.println("a : " + a);
        System.out.println("b : " + b);
    }
    static int[] reverseArrayStoreInNewArray(int[]arr){
        int n = arr.length;
        int[] newArray = new int[n];
                int j = 0;
        for (int i=n-1; i>=0; i--){
            newArray[j++] = arr[i];
        }
        return newArray;
    }
    static void swappingReverseArray(int[] arr, int i, int j){
        int tempStoreValue = arr[i];
        arr[i] = arr[j];
        arr[j] = tempStoreValue;
    }   static void reverseWithoutUsingNewArray(int[] arr){
        // 1st method
       int i=0, j = arr.length-1;
       while (i<j){
           swappingReverseArray(arr, i,j);
           i++;
           j--;
       }       // 2nd method
       /* * int j=arr.length-1;
        for (int i=0; i<j; i++, j--){
            swappingReverseArray(arr,i, j);
        } */



    }static int[] rotateArrayKthTime(int[] arr, int k){
        int n = arr.length;
         k = k % n;
         // if n is 4 and k is 3 then modulus is 1 --> k becomes 1
        System.out.println(k);
         int[] ans  = new int[n];
         int j = 0;
         for (int i = n - k; i < n ; i++ ) {
            ans[j++] = arr[i];
         }

         for (int i = 0; i < n-k; i++){
             ans[j++] = arr[i];
         }
         return ans;
    }

    static void reverse(int[] arr, int i , int j){
        while (i<j){
            swappingReverseArray(arr, i, j);
            i++;
            j--;
        }
    }
    static void rotateArrayInPlace(int[] arr, int k){
        int n = arr.length;
        k = k % n;
        reverse(arr, 0 , n-k-1);
        reverse(arr, n-k, n-1);
        reverse(arr, 0,n-1);
    }


   static void printArray(int[] arr){
        for (int j : arr) {
            System.out.print(j + " ");
            }
        }

        public static void main(String[] args) {
/*      *     int a = 9 ;
        int  b = 3;
        swappingValues(a,b);
        swappingUsingSumAndDifference(a,b);
        int[] arr = {1,2,3,4,5};
        int[] ans =  reverseArrayStoreInNewArray(arr);
        reverseWithoutUsingNewArray(arr);
        printArray(arr);
*/


            System.out.println("Rotating an array kth time ");
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter index size of the array ");
            int indexSize = sc.nextInt();
            int[] array = new int[indexSize];
            System.out.println("Enter " + indexSize + " numbers ");

            for (int i=0; i<array.length; i++){
                array[i] = sc.nextInt();
            }

//            System.out.println("How many times you want to rotate the vaLue");
//            int kth = sc.nextInt();

//            int[] ansKth = rotateArrayKthTime(array,kth);
//            printArray(ansKth);


//            System.out.println("Original  array ");
//            printArray(array);
//            System.out.println();
//            System.out.println("Array after reverse using In-place");
//              rotateArrayInPlace(array, kth);
//                    printArray(array);

            int [] freq = queryQuestion.convertArrayIntoFrequentArray(array);
                System.out.println("Enter number of query ");  // how many times you want to search in array
            int queNum = sc.nextInt();

            while (queNum>0){
                System.out.println("Enter number to be search in queue");
                int finNum = sc.nextInt();  // search value in queue
                if (freq[finNum] > 0){
                    System.out.println("Yes");
                }else {
                    System.out.println("No");
                }
                queNum--;
            }
        
    }
}

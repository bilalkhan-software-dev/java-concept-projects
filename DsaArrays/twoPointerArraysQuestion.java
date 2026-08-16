package DsaArrays;


import java.util.Scanner;

public class twoPointerArraysQuestion {

    static void swap (int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    static void reverse(int[] arr){
        int n = arr.length;
        int i=0; int j = n-1;
        while (i < j){
            swap(arr,i,j);
            i++;
            j--;
        }
    }static void sortedZerosAndOnes (int[] arr){
        int countZeros = 0; // 0 1 0 1 0 0
        for (int i=0; i<arr.length; i++){
            if (arr[i] == 0) {
                countZeros++; // countZeros = 4 zeros count
            }
        }

        for (int i = 0; i < arr.length; i++) {
            if (i < countZeros){  // suppose countZeros is 4
                    arr[i] = 0;
            }else {
                    arr[i] = 1;
            }
        }
        printArray(arr);
    }

    static void sortingZerosPointerApproach(int[] arr){
       int n = arr.length ;  // for  count length
        int left = 0 ;  // for increment the array
          int right = n-1;  // for decrement the array
       while (left < right){  // so important point if left is 3 (length is 6)and right is 4  after loop is closed
                                // if we missed it then it will show index out of bound error
           if (arr[left] == 1 && arr[right] == 0){
               swap(arr, left, right);
               left++;
               right--;
           }
           if (arr[left] == 0){
               left++;
           }
           if (arr[right] == 1){
               right--;
           }
       }
        printArray(arr);
    }

    static void sortedEvenAndOdd(int[] arr){
        int n = arr.length ;
        int left = 0 ,   right = n-1;
        while (left < right){
            if (arr[left] % 2 == 1 && arr[right] % 2 == 0){
                swap(arr, left, right);
                left++;
                right--;
            }
            if (arr[left] % 2 == 0){ // for check if even
                left++;
            }
            if (arr[right] % 2 == 1 ){ // for check if odd
                right--;
            }
        }
        printArray(arr);
    }

    static int[] sortSquaresNonDecreasing (int[] arr){
        int n = arr.length ;
        int left = 0, right = n-1;
        int[] ans = new int[n];
        int k = n-1;

        while (left <= right){
            if (Math.abs(arr[left]) > Math.abs(arr[right])){
                ans[k--] = arr[left] * arr[left];
                left++;
            }else {
                ans[k--] = arr[right] * arr[right];
                right--;
            }
        }
        return ans;
    }


    static int[] sortSquaresInReverseOrder (int[] arr){
        int n = arr.length;
        int i = 0 ,  j = n-1 ;
        int[] ans = new int[n];
        int k = 0 ;
        while (i <= j){
            if (Math.abs(arr[i]) > Math.abs(arr[j])){
                ans[k++] = arr[i] * arr[i];
                i++;
            }else {
                ans[k++] = arr[j] * arr[j];
                j--;
            }
        }
//        reverse(ans);  // If using this method array will be sorting like that 1 to 100
        return ans;
    }
    static void printArray(int[] arr){
        for (int j : arr) {
            System.out.print(j + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter index number ");
        int index = input.nextInt();
        int[] arr = new int[index] ;

        System.out.println("Enter " + index + " number " );
        for (int i= 0; i <arr.length ; i++) {
            arr[i] = input.nextInt();
        }

        System.out.println("Original array");
        printArray(arr);

//        System.out.println("Sorted zeros and Ones Array");
        // sorted zeros and ones basic approach
//        sortedZerosAndOnes(arr);

        // sorted zeros and ones using two pointer approach
//        sortingZerosPointerApproach(arr);

        // sorting integers and odd number
//        System.out.println("Sorting Even and Odd ");
//        sortedEvenAndOdd(arr);

        //  sorted integers in non-decreasing order
        int[] sortIntAns = sortSquaresNonDecreasing(arr);
        System.out.println("Sorted squares Array");
        printArray(sortIntAns);


        // Reverse sort using reverse method
//        System.out.println("Reversing the Sort Squares Array");
//        int[] sortInReverseAns = sortSquaresInReverseOrder(arr);
//        printArray(sortInReverseAns);


    }
}

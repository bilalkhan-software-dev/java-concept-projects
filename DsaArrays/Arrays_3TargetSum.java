package DsaArrays;

import java.util.Scanner;

class arrayManipulation {
    public static int uniqueNumberInArray(int[] arr) {
        int uniqueNum = -1;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    arr[i] = -1;
                    arr[j] = -1;
                } // if ends
            }
        } // loops ends here
        for (int j : arr) {
            if (j > 0) {
                uniqueNum = j;
            }
        }
        return uniqueNum;
    }

    public static int findMaximum(int[] arr) {
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static int findSecondMax(int[] arr) {
        int firstMaximum = findMaximum(arr);  // maximum is 5 we need to convert this into
        // finding  second maximum
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == firstMaximum) {
                arr[i] = Integer.MIN_VALUE;
            }  // condition ends here
        } // loop ends here
        int secondMax = findMaximum(arr);
        return secondMax;

    }

    public static int firstRepeatingNumber(int[] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] == array[j]) {
                    return array[i];
                }
            }
        }
        return -1;
    }

    // Quizzes """"" Find second-smallest number
        public static int findMin (int[] arrayOfMin){
        int maxIntForFindMin = Integer.MAX_VALUE;
            for (int i = 0; i < arrayOfMin.length; i++) {
                if (arrayOfMin[i] < maxIntForFindMin) {
                        maxIntForFindMin = arrayOfMin[i];
                }  // cond. end
            }   // loop end
            return maxIntForFindMin;
        }
        public static int findSecondMin (int[] arr){
        int min = findMin(arr);
        int n = arr.length;  // min is 5  & second min 4
            for (int i=0; i<n; i++) {
                if (arr[i] == min){
                    arr[i] = Integer.MAX_VALUE;
                }
            }
            return findMin(arr);
        }
}

public class Arrays_3TargetSum {

    void printArray(int[] arr){
        System.out.println("Your numbers");
        for (int j : arr) {
            System.out.printf(" %d ", j );
        }
    }

        public static  int pairSum(int[] arr, int targetSum){
        int n = arr.length;
        int targetOfSum =0;
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                if (arr[i] + arr[j] == targetSum){
                    targetOfSum++;
                }
            }
        }
        return  targetOfSum;
    }
        static int tripletSum (int[] arr, int targetSum){
        int n = arr.length;
        int target = 0 ;
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                for (int k = j+1; k <n ; k++) {
                    if (arr[i] + arr[j] + arr[k] == targetSum){
                        target++;
                    } // condition ends here
                }
            }
        } // loop i ends here
             return target;
    }
        public static void main(String[] args) {
        Arrays_3TargetSum obj = new Arrays_3TargetSum();
        Scanner input = new Scanner(System.in);

        System.out.println("Enter index size ");
        int indexSize = input.nextInt();
        int[] array = new int[indexSize];

        System.out.println("Enter " + indexSize + " numbers");
        for (int i = 0; i < array.length; i++) {
            array[i] = input.nextInt();
        }

//        System.out.println("Enter target sum ");
//        int targetSum = input.nextInt();
//        System.out.println(pairSum(array,targetSum));
//        System.out.println(tripletSum(array, targetSum));



            // Array Manipulation

//          System.out.println(arrayManipulation.uniqueNumberInArray(array));
            System.out.println("Maximum value in array is : " + arrayManipulation.findMaximum(array));
            System.out.println("Second maximum value in array is : " + arrayManipulation.findSecondMax(array));
            System.out.println("Repeating value in array is : " + arrayManipulation.firstRepeatingNumber(array));
            System.out.println("Minimum value in array is : " + arrayManipulation.findMin(array));
            System.out.println("Second minimum value is : " + arrayManipulation.findSecondMin(array));
    }
}

package DsaArrays;

import java.util.Scanner;

public class twoDimensional2ndPart {

    static int[][] transposeOfMatrix (int[][] arr, int rows, int columns){
        int n = arr.length;
        int[][] transpose = new int[columns][rows];
        for (int i=0; i<transpose.length; i++){
            for (int j=0; j<transpose[i].length; j++){
                transpose[i][j] = arr[j][i];
            }
        }
        return transpose;
    }

    static void transposeInPlace(int[][] arr, int rows, int columns){
        int n = arr.length;
        for (int i = 0; i < columns; i++){
            for (int j = i; j < rows; j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
//            print(arr);
        }
    }

    static void reverseArray (int[] arr){
        int i=0, j= arr.length-1 ;
        while (i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    static void rotate90DegreeClockWise(int[][] arr, int rows , int columns){
    transposeInPlace(arr, rows,columns);
    for (int i=0; i<arr.length; i++){
        reverseArray(arr[i]);
        }
    }

    static int[][] pascalTriangleNTimes(int n){
        int[][] printPascalAns = new int[n][];
        for (int i=0; i<n; i++){
            // 1.Properties : i-th rows has i+1 column
            printPascalAns[i] = new int[i+1];
            // 2.Properties first and last index is 1
            printPascalAns[i][0] = printPascalAns[i][i]= 1;
            // 3.Properties Using Pascal Formula
            for (int j=1; j<i; j++){
                printPascalAns[i][j] = printPascalAns[i-1][j] + printPascalAns[i-1][j-1];
            }
        }
        return printPascalAns;
    }



    static void print(int[][] arr){
        for (int[] i: arr){
            for (int j : i){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner input  = new Scanner(System.in);

//        System.out.println("Enter number of rows and columns for Matrix : 1  ");
//        int rowsLength = input.nextInt();
//        int columnsLength = input.nextInt();

//        int[][] multiArr1 = new int[rowsLength][columnsLength];
//        System.out.println("Enter matrix values ");
//        for (int i=0; i<rowsLength; i++){
//            for (int j=0; j<columnsLength; j++){
//                multiArr1[i][j] = input.nextInt();
//            }
//        }
//        System.out.println("Matrix Entered by the user ");
//        print(multiArr1);

//        System.out.println("Transpose Of Matrix <-<->->");
//        int[][] ans = transposeOfMatrix(multiArr1,rowsLength, columnsLength);
//                print(ans);

//        System.out.println("Transpose InPlace   <-<->->");
//        transposeInPlace(multiArr1, rowsLength,columnsLength);

//        System.out.println("Rotate a Matrix 90 Degree Clockwise ");
//        rotate90DegreeClockWise(multiArr1, rowsLength , columnsLength);
//        print(multiArr1);

        System.out.println("Pascal Triangle N Times");
        int n = input.nextInt();
        System.out.println("Enter number of times ");
        int[][] ans = pascalTriangleNTimes(n);
        print(ans);


    }
}

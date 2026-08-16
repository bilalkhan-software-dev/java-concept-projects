package DsaArrays;

import java.util.Scanner;

public class towDimensionalArrays {

    static void printSumOfTwoMatrices (int[][] arr1, int r1,int c1, int[][] arr2, int r2,int c2){
        if (r1 != r2 || c1!=c2){
            System.out.println("Wrong input -> Your matrix size is not same");
            return;
        }

        int[][] sum = new int[r1][c1];
        for (int i=0; i<r1; i++){
            for (int j=0; j<c1; j++){
                sum[i][j] = arr1[i][j] + arr2[i][j];
            }
        }
            printMultiArray(sum);
    }

    static void multiplicationOfTwoMatrices (int[][] arr1, int r1, int c1, int[][] arr2, int r2, int c2){
        if (r1!=c1){
            System.out.println("Wrong matrix length -> Wrong dimension ");
            return;
        }
        int[][] multiple = new int[r1][c2];
        for (int rows=0; rows<r1; rows++){
            for (int columns=0; columns<c2; columns++){
                // adding new loop for add value to array
                for (int k=0; k<c1; k++){
                    multiple[rows][columns] += arr1[rows][k] * arr2[k][columns];
                }   // this loop will multiply value and adding after 0th rows and jth columns
            }    // columns end here
        }  // rows ends here
        printMultiArray(multiple);
    }



    static void printMultiArray(int[][] arr){
        for (int []i : arr){
            for (int j : i){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
         Scanner input  = new Scanner(System.in);

        System.out.println("Enter number of rows and columns for Matrix : 1  ");
         int rowsLength = input.nextInt();
        int columnsLength = input.nextInt();

        int[][] multiArr1 = new int[rowsLength][columnsLength];
        System.out.println("Enter matrix values ");
        for (int i=0; i<rowsLength; i++){
            for (int j=0; j<columnsLength; j++){
                multiArr1[i][j] = input.nextInt();
            }
        }

        System.out.println("Enter number of rows and columns for Matrix : 2");
        int rowsLengthMatrix2 = input.nextInt();
        int columnsLengthMatrix2 = input.nextInt();

        int[][] multiArr2 = new int[rowsLengthMatrix2][columnsLengthMatrix2];
        System.out.println("Enter Matrix  2 value");

        for (int i = 0; i < rowsLengthMatrix2; i++) {
            for (int j = 0; j < columnsLengthMatrix2; j++) {
                multiArr2[i][j] = input.nextInt();
            }
        }


        System.out.println("Matrix 1 ");
        printMultiArray(multiArr1);
        System.out.println("Matrix 2");
        printMultiArray(multiArr2);

//        System.out.println("The Addition of two Matrices ");
//        printSumOfTwoMatrices(multiArr1, rowsLength, columnsLength,   multiArr2, rowsLengthMatrix2, columnsLengthMatrix2);

        System.out.println("Multiplication of two matrices ");
        multiplicationOfTwoMatrices(multiArr1, rowsLength, columnsLength, multiArr2, rowsLengthMatrix2, columnsLengthMatrix2);

        System.out.println("Reversing a 2D-Arrays");



    }
}

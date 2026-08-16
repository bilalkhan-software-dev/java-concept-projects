package LEARNING;

public class matrices_using_arrays {
    public static void main(String[] args) {
     /**
         Scanner input  = new Scanner(System.in);
        System.out.print(" Enter rows no of 1 matrix  : "  );
        int mat_1_row = input.nextInt();
        System.out.print(" Enter columns no of 1st matrix  : "  );
        int mat_1_col = input.nextInt();
        System.out.print(" Enter rows no of 2nd matrix  : "  );
        int mat_2_row = input.nextInt();
        System.out.print(" Enter columns no of 2nd matrix  : "  );
        int mat_2_col = input.nextInt();
        if (mat_1_row==mat_1_col && mat_2_row==mat_2_col){

            int [][] mat1 = new int[mat_1_row][mat_1_col]; // for 1ST matrices

            int [][] mat2 = new int[mat_2_row][mat_2_col]; // for 2nd matrices

            int [][] sum  = new int[mat_1_col][mat_2_row]; // for summing

            // for input element of 1st matrices
            System.out.println(" Enter value of 1st matrix ");
            for (int i=0; i<mat_1_row; i++){
                for (int j=0; j<mat_1_col; j++){
                    mat1[i][j] = input.nextInt();
                }
            }
            //  for input element of 2nd matrices
            System.out.println(" Enter value of 2nd  matrix ");
            for (int i=0; i<mat_2_row; i++){
                for (int j=0; j<mat_2_col; j++){
                    mat2[i][j] = input.nextInt();
                }
            }
            // display first matrix
            System.out.println(" This is first matrix as you typed  ");
            for (int i=0; i<mat_1_row; i++){
                for (int j=0; j<mat_1_col; j++){
                    System.out.print(mat1[i][j] + " ");
                }
                System.out.println();
            }
            // display 2nd matrix
            System.out.println("This is 2nd matrix as you typed ");
            for (int i=0; i<mat_2_row; i++){
                for (int j=0; j<mat_2_col; j++){
                    System.out.print(mat2[i][j]+ " ");
                }
                System.out.println();
            }

            // in addition of matrices
            for (int i=0; i<mat_1_row; i++ ){
                for (int j=0; j<mat_2_col; j++){
                //    for (int k=0; k<mat_1_col; k++) {
                        sum[i][j] = mat1[i][j] + mat2[i][j];
                //    }
                }
            }
            System.out.println("The sum of matrices is ");
            for (int i=0; i<mat_1_row; i++){
                for (int j=0; j<mat_2_col; j++){
                    System.out.print(sum[i][j]+ " ");
                }
                System.out.println();
            }
        }
        else {
            System.out.println(" Addition would not be possible because rows and column not same in both matrices ! ");
        }
      **/


     // the value is sorted or not ==> sorted means value is exact in sequence
        /**
     boolean isSorted = true ;
     Scanner sc = new Scanner(System.in);
     int n = sc.nextInt();
     int [] num_of_sorted = new int[n];
     for (int i=0; i<n; i++){
         num_of_sorted [i] = sc.nextInt();
     }
     for (int i=0; i<num_of_sorted.length-1; i++){
         if ( num_of_sorted[i] > num_of_sorted[i+1]){
             isSorted = false;
             break;
         }

     }
     if (isSorted){
         System.out.println("this is sorted ");
     }
     else {
         System.out.println("this is not sorted");
     }
         **/



    }
}

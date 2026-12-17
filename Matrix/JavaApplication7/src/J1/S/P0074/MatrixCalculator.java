package J1.S.P0074;

public class MatrixCalculator {

    public static int[][] additionMatrix(int[][] matrix1, int[][] matrix2, boolean testMode) {
        int row = matrix1.length;
        int column = matrix1[0].length;
        int[][] matrixResult = new int[row][column];
        // loop through each index row of  matrix result 
        for (int i = 0; i < row; i++) {
            // loop through each index column of matric result 
            for (int j = 0; j < column; j++) {
                matrixResult[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }
        return matrixResult;
    }

    public static int[][] subtractionMatrix(int[][] matrix1, int[][] matrix2, boolean testMode) {
        int row = matrix1.length;
        int column = matrix1[0].length;
        int[][] matrixResult = new int[row][column];
        // loop through each index row of  matrix matric result  
        for (int i = 0; i < row; i++) {
            // loop through each index column of matric result  
            for (int j = 0; j < column; j++) {
                matrixResult[i][j] = matrix1[i][j] - matrix2[i][j];
            }
        }
        return matrixResult;
    }

    public static int[][] multiplicationMatrix(int[][] matrix1, int[][] matrix2, boolean testMode) {
        int row = matrix1.length;
        int column = matrix2[0].length;
        int[][] matrixResult = new int[row][column];
        // check if test mode is on
        if (testMode) {
            System.out.println("-------- Test Mode --------");
        }
        // loop through each row of matric result 
        for (int i = 0; i < row; i++) {
            // loop through each column of matric result
            for (int j = 0; j < column; j++) {
                int sum = 0;
                // check if test mode is on
                if (testMode) {
                    System.out.print("Matrix[" + (i + 1) + "]" + "[" + (j + 1) + "] = ");
                }
                // loop through each element of Row matrix 1,element of column matric2
                for (int k = 0; k < matrix2.length; k++) {
                    sum += matrix1[i][k] * matrix2[k][j];
                    // check if test mode is on
                    if (testMode) {
                        System.out.print(matrix1[i][k] + "*" + matrix2[k][j]);
                        // check if k is not the last index
                        if (k < matrix2.length - 1) {
                            System.out.print(" + ");
                        }
                    }
                }
                matrixResult[i][j] = sum;
                // check if test mode is on
                if (testMode) {
                    System.out.println(" = " + matrixResult[i][j]);
                }
            }
        }
        return matrixResult;
    }
}

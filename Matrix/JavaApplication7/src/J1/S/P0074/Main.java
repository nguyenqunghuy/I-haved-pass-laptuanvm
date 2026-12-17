package J1.S.P0074;


public class Main {

    public static void main(String[] args) {
        do {
            //1 Display a menu 
            displayMenu();
            //2 input select an option
            int selectOption = inputData.inputIntegerInRange("Your choice:", "Choice must in[1,4]", 1, 4);
            //3 based on the selected option
            switch (selectOption) {
                //Option 1: Addition matrixes
                case 1: {
                    // display title
                    displayTitle("-------- Addition --------");
                    // input matrix 1
                    int[][] matrix1 = inputData.inputMatrix(1);
                    // input matrix 2 with same size matrix 1
                    int[][] matrix2 = inputData.inputMatrixWithSameSize(2, matrix1);
                    // calculator addition of 2 matrixes 
                    int[][] matrixResult = MatrixCalculator.additionMatrix(matrix1, matrix2,true);
                    // display result
                    displayResult(matrix1,matrix2,"+",matrixResult);
                    break;
                }
                //Option 2: Subtraction matrixes
                case 2: {
                    // display title
                    displayTitle("------ Subtraction ------");
                    // input matrix 1
                    int[][] matrix1 = inputData.inputMatrix(1);
                    // input matrix 2 with same size matrix 1
                    int[][] matrix2 = inputData.inputMatrixWithSameSize(2,matrix1);
                    // calculator Subtraction of 2 matrixes 
                    int[][] matrixResult = MatrixCalculator.subtractionMatrix(matrix1, matrix2,true);
                    // display result
                    displayResult(matrix1,matrix2,"-",matrixResult);
                    break;
                }
                //Option 3: Multiplication matrixes
                case 3: {
                    // display title
                    displayTitle("-------- Multiplication --------");
                    // input matrix 1
                    int[][] matrix1 = inputData.inputMatrix(1);
                    // input matrix 2 with same row of matric 1
                    int[][] matrix2 = inputData.inputMatrixWithSameRow(2,matrix1);
                    // calculator Multiplication of 2 matrixes 
                    int[][] matrixResult = MatrixCalculator.multiplicationMatrix(matrix1, matrix2,true);
                    // display result
                    displayResult(matrix1,matrix2,"*",matrixResult);
                    break;
                }
                //Option 4: Exit program
                case 4:
                    return;
            }
            // loop run infinity
        } while (true);
    }

    private static void displayMenu() {
        System.out.println(
                "======= Calculator program ======\n"
                + "1. Addition Matrix\n"
                + "2. Subtraction Matrix\n"
                + "3. Multiplication Matrix\n"
                + "4. Quit");
    }

    private static void displayTitle(String message) {
        System.out.println(message);
    }

    private static void displayResult(int[][] matrix1, int[][] matrix2, String operationCharater, int[][] matrixResult) {
        System.out.println("-------- Result --------");
        displayMatrix(matrix1);
        System.out.println(operationCharater);
        displayMatrix(matrix2);
         System.out.println("=");
        displayMatrix(matrixResult);
        
    }

    private static void displayMatrix(int[][] matrix) {
        int row = matrix.length;
        int colum =matrix[0].length;
        // loop through each index row of matrix 
        for (int i = 0; i < row; i++) {
            // loop through each index colum of matrix 
            for (int j = 0; j < colum; j++) {
                System.out.print("["+matrix[i][j]+"]");
            }
            System.out.println("");
        }
    }
    
    

}

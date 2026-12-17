package J1.S.P0074;

import java.util.Scanner;

public class inputData {

    public static int inputIntegerInRange(String message, String errorMessage, int minValue, int maxValue) {
        Scanner sc = new Scanner(System.in);
        // loop run infinity
        while (true) {
            System.out.print(message);
            String valueInput = sc.nextLine();
            // check if value is Empty
            if (valueInput.isEmpty()) {
                System.out.println("Value is empty !");
                continue;
            }
            try {
                int number = Integer.parseInt(valueInput);
                //check if number not in range form min to max 
                if ((number < minValue) || (maxValue < number)) {
                    System.out.println("Input value must be in range [" + minValue + " , " + maxValue + "]");
                    continue;
                }
                return number;
            } catch (NumberFormatException e) {
                System.out.println(errorMessage);
            }
        }
    }

    public static int[][] inputMatrix(int matrixNumber) {
        int row = inputIntegerInRange("Enter Row Matrix " + matrixNumber + ":", "Row must be the number", 1, Integer.MAX_VALUE);
        int column = inputIntegerInRange("Enter Cloum Matrix " + matrixNumber + ":", "Cloum must be the number", 1, Integer.MAX_VALUE);
        int[][] matrix = new int[row][column];
        // loop through each index row of matrix 
        for (int i = 0; i < row; i++) {
            // loop through each index column of matrix 
            for (int j = 0; j < column; j++) {
                matrix[i][j] = inputIntegerInRange("Enter Matrix" + matrixNumber + "[" + (i + 1) + "]" + "[" + (j + 1) + "]:",
                         "Values of matrix must is digit",
                         Integer.MIN_VALUE, Integer.MAX_VALUE);
            }
        }
        return matrix;
    }

    public static int[][] inputMatrixWithSameSize(int matrixNumber, int[][] matrix1) {
        int row = inputIntegerInRange("Enter Row Matrix " + matrixNumber + ":", "Row must equal row of matrix"+ matrixNumber, matrix1.length, matrix1.length);
        int column = inputIntegerInRange("Enter Cloum Matrix" + matrixNumber + ":", "Cloum must equal row of matrix "+ matrixNumber, matrix1[0].length, matrix1[0].length);
        int[][] matrix = new int[row][column];
        // loop through each index row of matrix 
        for (int i = 0; i < row; i++) {
            // loop through each index column of matrix 
            for (int j = 0; j < column; j++) {
                matrix[i][j] = inputIntegerInRange("Enter Matrix" + matrixNumber + "[" + (i + 1) + "]" + "[" + (j + 1) + "]:",
                         "Values of matrix must is digit",
                         Integer.MIN_VALUE, Integer.MAX_VALUE);
            }
        }
        return matrix;
    }

    public static int[][] inputMatrixWithSameRow(int matrixNumber, int[][] matrix1) {
        int row = inputIntegerInRange("Enter Row Matrix " + matrixNumber + ":", "Row must equal column of matrix"+ matrixNumber, matrix1[0].length, matrix1[0].length);
        int column = inputIntegerInRange("Enter Cloum Matrix " + matrixNumber + ":", "Cloum must be the number", 1, Integer.MAX_VALUE);
        int[][] matrix = new int[row][column];
        // loop through each index row of matrix 
        for (int i = 0; i < row; i++) {
            // loop through each index column of matrix 
            for (int j = 0; j < column; j++) {
                matrix[i][j] = inputIntegerInRange("Enter Matrix" + matrixNumber + "[" + (i + 1) + "]" + "[" + (j + 1) + "]:",
                         "Values of matrix must is digit",
                         Integer.MIN_VALUE, Integer.MAX_VALUE);
            }
        }
        return matrix;

    }

}

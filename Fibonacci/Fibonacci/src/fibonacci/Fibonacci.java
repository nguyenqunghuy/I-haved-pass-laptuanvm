package fibonacci;

public class Fibonacci {

    public static void main(String[] args) {
        //1: Use recursion method to find 45 sequence Fibonacci 
        int[] array = generateFibonacciRecursion(45, false);
        //2: Display to screen
        displayArray(array);
    }

    private static int[] generateFibonacciRecursion(int size, boolean testMode) {
        int[] arr = new int[size];
        findFibonacciSequence(0, arr, testMode);
        return arr;
    }

    private static void displayArray(int[] arr) {
        System.out.println("The " + arr.length + " sequence fibonacci:");
        // loop use to access each element of array
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);

            // check if i is not the last index
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("");
    }

    private static void findFibonacciSequence(int count, int[] array, boolean testMode) {
        // check if count is equal to length of array
        if (count == array.length) {
            return;
        }
        // check if count is 0 or 1
        if ((count == 0) || (count == 1)) {
            array[count] = count;
            //check if test mode is on
            if (testMode) {
                System.out.println((count + 1) + ": " + array[count]);
            }
            // check if count is greater than 1
        } else {
            array[count] = array[count - 1] + array[count - 2];
            //check if test mode is on
            if (testMode) {
                System.out.println((count + 1) + ": " + array[count - 1] + " + " + array[count - 2] + " = " + array[count]);
            }
        }
        findFibonacciSequence(count + 1, array, testMode);

    }

}

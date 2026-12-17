package j1.s.p0006;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class J1SP0006 {

    public static void main(String[] args) {
        //1 Enter size of array
        int sizeArr = inputPositiveNumber("Enter number of array:");
        //2 Enter the number to search
        int searchValue = inputPositiveNumber("Enter search value:");
        //3 Genarate  random integer for array
        //int[] array = generateRandomArray(sizeArr);
        int[] array = {1, 1, 1, 1, 3, 4, 6, 8, 9, 9};
        //4 Sort Array 
        sortArray(array);
        //5 Display array
        displayArr(array);
        //6 Find index of search value by Binary search
        int index = searchBinary(array, searchValue, false);
        //7 Display the index of search number
        displaySearchResult(searchValue, index);
    }

    private static int inputPositiveNumber(String messege) {
        Scanner sc = new Scanner(System.in);
        // loop run infinity
        while (true) {
            System.out.println(messege);
            String value = sc.nextLine();
            // check if value is Empty
            if (value.isEmpty()) {
                System.out.println("Value is empty !");
                continue;
            }
            try {
                int number = Integer.parseInt(value);
                // check if number is less than or equal to 0
                if (number <= 0) {
                    System.out.println("Please enter positive positive number");
                    continue;
                }
                return number;
            } catch (NumberFormatException e) {
                System.out.println("Input must be an integer number");
            }
        }
    }

    private static int[] generateRandomArray(int sizeArr) {
        Random random = new Random();
        int[] arr = new int[sizeArr];
        // loop through each index of array
        for (int i = 0; i < sizeArr; i++) {
            arr[i] = random.nextInt(sizeArr);
        }
        return arr;
    }

    private static void sortArray(int[] array) {
        Arrays.sort(array);
    }

    private static void displayArr(int[] array) {
        System.out.print("Sorted array: [");
        // loop use to access each element of array
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            // check if element is not the last index
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    private static int searchBinary(int[] array, int searchValue, boolean testMode) {
        int countStep = 1;
        int leftIndex = 0, rightIndex = array.length - 1;
        // loop until the left index is greater than the right index
        while (leftIndex <= rightIndex) {
            int midIndex = (leftIndex + rightIndex) / 2;
            // check if middle element is equal to search value
            if (array[midIndex] == searchValue) {
                // check if test mode is on
                if (testMode) {
                    System.out.print("Step " + countStep
                            + "(middle element is " + array[midIndex]
                            + " == " + searchValue + "):   ");
                    displayArrayWithMiddleElement(array, midIndex);
                    countStep++;
                }
                return midIndex;
            }
            // check if middle element is less than search value
            if (array[midIndex] < searchValue) {
                /// check if test mode is on
                if (testMode) {
                    System.out.print("Step " + countStep
                            + "(middle element is " + array[midIndex]
                            + " < " + searchValue + "):   ");
                    displayArrayWithMiddleElement(array, midIndex);
                    countStep++;
                }
                leftIndex = midIndex + 1;
            } else {
                // check if test mode is on
                if (testMode) {
                    System.out.print("Step " + countStep
                            + "(middle element is " + array[midIndex]
                            + " > " + searchValue + "):   ");
                    displayArrayWithMiddleElement(array, midIndex);
                    countStep++;
                }
                rightIndex = midIndex - 1;
            }
        }
        // check if test mode is on
        if (testMode) {
            System.out.println("Step " + countStep
                    + "(searched value is absent):     ");
            countStep++;
        }
        return -1;
    }

    private static void displaySearchResult(int searchValue, int index) {
        // check if search value is found
        if (index >= 0) {
            System.out.println("Found " + searchValue + " at index: " + index);
        } else {
            System.out.println("Not found " + searchValue + " in array");
        }
    }
    
    private static void displayArrayWithMiddleElement(int[] array, int midIndex) {
        // loop use to access each element of array
        for (int i = 0; i < array.length; i++) {
           // check if element if midIndex
           if(i==midIndex){
               System.out.print("["+array[i]+"] ");
           }else{
               System.out.print(array[i]+" ");
           }
        }
        System.out.println("");
    }
}

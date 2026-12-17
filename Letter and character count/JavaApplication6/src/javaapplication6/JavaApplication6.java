package javaapplication6;

import java.util.Map;
import java.util.Scanner;
import java.util.StringTokenizer;
import java.util.TreeMap;

public class JavaApplication6 {

    public static void main(String[] args) {
        //  1. input the string value
        String content = inputStringValue();
        //  2. Count number of letter
        Map<String, Integer> letterCount = countLetter(content);
        //  3. count number of characters
        Map<Character, Integer> characterCount = countCharacter(content);
        //  4. Display number of letters
        displayResult(letterCount, characterCount);
    }

    private static String inputStringValue() {
        Scanner sc = new Scanner(System.in);
        // loop run infinity
        while (true) {
            System.out.println("Enter your content:");
            String inputString = sc.nextLine().trim();
            // check if value null
            if (inputString.isEmpty()) {
                System.out.println("value input null");
                continue;
            }
            return inputString;
        }

    }

    private static Map<String, Integer> countLetter(String content) {
        Map<String, Integer> map = new TreeMap<String, Integer>();
        StringTokenizer string = new StringTokenizer(content," ");
        //  check if string null
        while (string.hasMoreTokens()) {
            String letter = string.nextToken();
            //  check if map contain letter
            if (map.containsKey(letter)) {
                map.put(letter, map.get(letter) + 1);
            } else {
                map.put(letter, 1);
            }
        }
        return map;
    }

    private static Map<Character, Integer> countCharacter(String content) {
        Map<Character, Integer> map = new TreeMap<Character, Integer>();
        // loop throogh each character of content
        for (char c : content.toCharArray()) {
            // check if c not is space
            if (c != ' ') {
                //  check if map contain charater
                if (map.containsKey(c)) {
                    map.put(c, map.get(c) + 1);
                } else {
                    map.put(c, 1);
                }
            }

        }
        return map;
    }

    private static void displayResult(Map<String, Integer> letterCount, Map<Character, Integer> characterCount) {
        System.out.println(letterCount);
        System.out.println(characterCount);
    }

}

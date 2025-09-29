import java.util.Scanner;

/**
 * Recursion class
 * @author: Keller Yan
 * @version: Java 11
 */
public class Recursion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Part 1
        System.out.println("Enter a string:");
        String str = scanner.nextLine();
        System.out.println("Enter a character:");
        char c = scanner.next().charAt(0);
        int occurences = count(str, c);
        System.out.println(String.format("%c appears %d times in \"%s\"", c, occurences, str));

        // Part 2
        System.out.println("Enter a string:");
        scanner.nextLine(); // avoid detecting newline as input
        str = scanner.nextLine();
        permutations(str);
        scanner.close();
    }

    /**
     * Count the number of occurences of a specific letter in a string
     * @param str the string to count from
     * @param c the specific letter
     * @return number of occurences of the letter in the string
     */
    public static int count(String str, char c) {
        if (str.length() == 0) {
            return 0;
        }

        int found = (str.charAt(0) == c) ? 1 : 0;
        return found + count(str.substring(1), c);
    }

    /**
     * Print all permutations of the given string
     * @param s the string to permutate
     */
    public static void permutations(String s) {
        permutations("", s);
    }

    /**
     * Helper recursive method to print all pemutations of the given string
     * @param s1 buffer where characters are moved to
     * @param s2 appended part of the string
     */
    public static void permutations(String s1, String s2) {
        if (s2.length() == 0) {
            System.out.println(s1);;
        }

        for (int i = 0; i < s2.length(); i++) {
            permutations(s1 + s2.charAt(i), s2.substring(0, i) + s2.substring(i + 1));
        }
    }

}
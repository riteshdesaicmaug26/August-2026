import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a word to check whether it is a palidrome: ");
        String word = sc.nextLine();
        String reverseString = "";

        for (int i = word.length() - 1; i >= 0; i--) {
            reverseString += word.charAt(i);
        }

        if (word.equalsIgnoreCase(reverseString)) {
            System.out.println(word + " is a palindrome");
        } else {
            System.out.println(word + " is not a palindrome");
        }
    }

}

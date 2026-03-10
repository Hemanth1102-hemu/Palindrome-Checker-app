public class  PalindromeCheckerApp{

    public static void main(String[] args) {

        // Hardcoded string
        String word = "madam";

        // Variable to store reversed string
        String reverse = "";

        // Reverse the string
        for (int i = word.length() - 1; i >= 0; i--) {
            reverse = reverse + word.charAt(i);
        }

        // Check if palindrome
        if (word.equals(reverse)) {
            System.out.println("The word '" + word + "' is a Palindrome.");
        } else {
            System.out.println("The word '" + word + "' is NOT a Palindrome.");
        }
    }
}
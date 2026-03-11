public class PalindromeCheckerApp {


        public static void main(String[] args) {

            // String to check
            String word = "radar";

            // Convert string to character array
            char[] characters = word.toCharArray();

            // Two pointers
            int start = 0;
            int end = characters.length - 1;

            boolean isPalindrome = true;

            // Compare characters from both ends
            while (start < end) {

                if (characters[start] != characters[end]) {
                    isPalindrome = false;
                    break;
                }

                start++;
                end--;
            }

            // Display result
            if (isPalindrome) {
                System.out.println(word + " is a Palindrome.");
            } else {
                System.out.println(word + " is NOT a Palindrome.");
            }
        }
    }
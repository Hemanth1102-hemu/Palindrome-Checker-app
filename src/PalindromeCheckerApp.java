 public class  PalindromeCheckerApp {


         public static void main(String[] args) {

             String text = "Never Odd Or Even";

             String normalized = text.replaceAll("\\s+", "").toLowerCase();

             boolean isPalindrome = true;

             int start = 0;
             int end = normalized.length() - 1;

             while (start < end) {

                 if (normalized.charAt(start) != normalized.charAt(end)) {
                     isPalindrome = false;
                     break;
                 }

                 start++;
                 end--;
             }

             if (isPalindrome) {
                 System.out.println("\"" + text + "\" is a Palindrome (ignoring case and spaces).");
             } else {
                 System.out.println("\"" + text + "\" is NOT a Palindrome.");
             }
         }
     }
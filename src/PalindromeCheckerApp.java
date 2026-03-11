 PalindromeCheckerApp {
    import java.util.Queue;
import java.util.LinkedList;
import java.util.Stack;

     public class  PalindromeCheckerApp {

         public static void main(String[] args) {

             // String to check
             String word = "level";

             // Create Queue and Stack
             Queue<Character> queue = new LinkedList<>();
             Stack<Character> stack = new Stack<>();

             // Add characters to Queue and Stack
             for (int i = 0; i < word.length(); i++) {
                 char ch = word.charAt(i);
                 queue.add(ch);      // Enqueue
                 stack.push(ch);     // Push
             }

             boolean isPalindrome = true;

             // Compare Queue dequeue with Stack pop
             while (!queue.isEmpty()) {

                 char fromQueue = queue.remove();  // Dequeue
                 char fromStack = stack.pop();     // Pop

                 if (fromQueue != fromStack) {
                     isPalindrome = false;
                     break;
                 }
             }

             // Print result
             if (isPalindrome) {
                 System.out.println(word + " is a Palindrome.");
             } else {
                 System.out.println(word + " is NOT a Palindrome.");
             }
         }
     }
 }
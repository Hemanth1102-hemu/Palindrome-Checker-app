import java.util.Stack;
import java.util.Deque;
import java.util.LinkedList;

public class PalindromeCheckerApp {

    public static boolean twoPointerCheck(String word) {

        int start = 0;
        int end = word.length() - 1;

        while (start < end) {
            if (word.charAt(start) != word.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    public static boolean stackCheck(String word) {

        Stack<Character> stack = new Stack<>();

        for (char c : word.toCharArray()) {
            stack.push(c);
        }

        for (char c : word.toCharArray()) {
            if (c != stack.pop()) {
                return false;
            }
        }
        return true;
    }

    public static boolean dequeCheck(String word) {

        Deque<Character> deque = new LinkedList<>();

        for (char c : word.toCharArray()) {
            deque.addLast(c);
        }

        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast()) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        String word = "racecar";

        long start1 = System.nanoTime();
        twoPointerCheck(word);
        long end1 = System.nanoTime();

        long start2 = System.nanoTime();
        stackCheck(word);
        long end2 = System.nanoTime();

        long start3 = System.nanoTime();
        dequeCheck(word);
        long end3 = System.nanoTime();

        System.out.println("Performance Comparison (nanoseconds):");
        System.out.println("Two Pointer Method: " + (end1 - start1));
        System.out.println("Stack Method: " + (end2 - start2));
        System.out.println("Deque Method: " + (end3 - start3));
    }
}
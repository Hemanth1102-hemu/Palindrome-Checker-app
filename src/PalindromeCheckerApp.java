 public class  PalindromeCheckerApp {


         static class Node {
             char data;
             Node next;

             Node(char data) {
                 this.data = data;
                 this.next = null;
             }
         }

         public static boolean isPalindrome(Node head) {

             if (head == null || head.next == null)
                 return true;

             Node slow = head;
             Node fast = head;

             while (fast.next != null && fast.next.next != null) {
                 slow = slow.next;
                 fast = fast.next.next;
             }

             Node prev = null;
             Node current = slow.next;

             while (current != null) {
                 Node nextNode = current.next;
                 current.next = prev;
                 prev = current;
                 current = nextNode;
             }

             Node firstHalf = head;
             Node secondHalf = prev;

             while (secondHalf != null) {
                 if (firstHalf.data != secondHalf.data) {
                     return false;
                 }
                 firstHalf = firstHalf.next;
                 secondHalf = secondHalf.next;
             }

             return true;
         }

         public static void main(String[] args) {

             String word = "level";

             Node head = new Node(word.charAt(0));
             Node current = head;

             for (int i = 1; i < word.length(); i++) {
                 current.next = new Node(word.charAt(i));
                 current = current.next;
             }

             if (isPalindrome(head)) {
                 System.out.println(word + " is a Palindrome.");
             } else {
                 System.out.println(word + " is NOT a Palindrome.");
             }
         }
     }
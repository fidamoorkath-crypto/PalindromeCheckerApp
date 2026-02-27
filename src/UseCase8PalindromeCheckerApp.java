import java.util.Scanner;

public class UseCase8PalindromeCheckerApp {

    private static class Node {
        char data;
        Node next;

        Node(char data) {
            this.data = data;
        }
    }

    private static Node buildList(String s) {
        if (s == null) return null;
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) sb.append(Character.toLowerCase(c));
        }
        Node head = null, tail = null;
        for (int i = 0; i < sb.length(); i++) {
            Node n = new Node(sb.charAt(i));
            if (head == null) head = tail = n;
            else {
                tail.next = n;
                tail = n;
            }
        }
        return head;
    }

    private static Node reverse(Node head) {
        Node prev = null;
        Node cur = head;
        while (cur != null) {
            Node next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return prev;
    }

    private static boolean isPalindrome(Node head) {
        if (head == null || head.next == null) return true;

        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        Node secondStart = (fast != null) ? slow.next : slow; // skip middle on odd length
        Node secondReversed = reverse(secondStart);

        Node p1 = head, p2 = secondReversed;
        boolean palindrome = true;
        while (p2 != null) {
            if (p1.data != p2.data) {
                palindrome = false;
                break;
            }
            p1 = p1.next;
            p2 = p2.next;
        }

        // Optional: restore list (reverse second half back)
        Node restored = reverse(secondReversed);
        if (fast != null) { // odd length
            slow.next = restored;
        } else {
            // find node before secondStart to attach restored
            Node temp = head;
            while (temp != null && temp.next != secondStart) temp = temp.next;
            if (temp != null) temp.next = restored;
        }

        return palindrome;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string to check (press Enter to use default tests): ");
        String input = scanner.nextLine();
        if (input == null || input.isEmpty()) {
            String[] tests = {"racecar", "A man, a plan, a canal: Panama", "hello", "", "Never odd or even"};
            for (String t : tests) {
                Node head = buildList(t);
                System.out.printf("Input: %s -> %s\n", t, isPalindrome(head) ? "Palindrome" : "Not a palindrome");
            }
        } else {
            Node head = buildList(input);
            System.out.println(isPalindrome(head) ? "Palindrome" : "Not a palindrome");
        }
        scanner.close();
    }
}

import java.util.Deque;
import java.util.LinkedList;

public class DequeStrategy implements PalindromeStrategy {

    private String normalize(String s) {
        if (s == null) return "";
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                sb.append(Character.toLowerCase(c));
            }
        }
        return sb.toString();
    }

    @Override
    public boolean isPalindrome(String s) {
        String normalized = normalize(s);
        if (normalized.length() <= 1) return true;

        Deque<Character> deque = new LinkedList<>();

        // Populate deque with all characters
        for (char c : normalized.toCharArray()) {
            deque.add(c);
        }

        // Compare from both ends
        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast()) {
                return false;
            }
        }
        return true;
    }
}

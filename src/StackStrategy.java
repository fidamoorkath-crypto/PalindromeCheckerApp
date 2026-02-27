import java.util.Stack;

public class StackStrategy implements PalindromeStrategy {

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

        Stack<Character> stack = new Stack<>();
        int mid = normalized.length() / 2;

        // Push first half onto stack
        for (int i = 0; i < mid; i++) {
            stack.push(normalized.charAt(i));
        }

        // Skip middle character if odd length
        int start = (normalized.length() % 2 == 0) ? mid : mid + 1;

        // Compare second half with stack
        for (int i = start; i < normalized.length(); i++) {
            if (stack.isEmpty() || stack.pop() != normalized.charAt(i)) {
                return false;
            }
        }
        return true;
    }
}

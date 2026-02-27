import java.util.Scanner;

public class UseCase10PalindromeCheckerApp {

    private static String normalize(String s) {
        if (s == null) return "";
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                sb.append(Character.toLowerCase(c));
            }
        }
        return sb.toString();
    }

    public static boolean isPalindrome(String s) {
        String normalized = normalize(s);
        if (normalized.length() <= 1) return true;
        
        int left = 0, right = normalized.length() - 1;
        while (left < right) {
            if (normalized.charAt(left) != normalized.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string to check (press Enter to use default tests): ");
        String input = scanner.nextLine();
        
        if (input == null || input.isEmpty()) {
            String[] tests = {
                "A man, a plan, a canal: Panama",
                "race car",
                "Was it a car or a cat I saw?",
                "Madam, I'm Adam",
                "hello world",
                "",
                "12321",
                "12345",
                "Never odd or even"
            };
            for (String t : tests) {
                System.out.printf("Input: \"%s\" -> %s\n", t, isPalindrome(t) ? "Palindrome" : "Not a palindrome");
            }
        } else {
            System.out.println(isPalindrome(input) ? "Palindrome" : "Not a palindrome");
        }
        scanner.close();
    }
}

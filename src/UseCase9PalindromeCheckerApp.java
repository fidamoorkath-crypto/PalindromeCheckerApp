import java.util.Scanner;

public class UseCase9PalindromeCheckerApp {

    private static String normalize(String s) {
        if (s == null) return "";
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) sb.append(Character.toLowerCase(c));
        }
        return sb.toString();
    }

    private static boolean isPalindromeRecursive(char[] arr, int left, int right) {
        if (left >= right) return true;
        if (arr[left] != arr[right]) return false;
        return isPalindromeRecursive(arr, left + 1, right - 1);
    }

    public static boolean isPalindrome(String s) {
        String norm = normalize(s);
        if (norm.length() <= 1) return true;
        return isPalindromeRecursive(norm.toCharArray(), 0, norm.length() - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string to check (press Enter to use default tests): ");
        String input = scanner.nextLine();
        if (input == null || input.isEmpty()) {
            String[] tests = {"racecar", "A man, a plan, a canal: Panama", "hello", "", "No lemon, no melon"};
            for (String t : tests) {
                System.out.printf("Input: %s -> %s\n", t, isPalindrome(t) ? "Palindrome" : "Not a palindrome");
            }
        } else {
            System.out.println(isPalindrome(input) ? "Palindrome" : "Not a palindrome");
        }
        scanner.close();
    }
}

import java.util.Scanner;

public class UseCase11PalindromeCheckerApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string to check (press Enter to use default tests): ");
        String input = scanner.nextLine();

        if (input == null || input.isEmpty()) {
            // Run default tests
            String[] tests = {
                "A man, a plan, a canal: Panama",
                "race car",
                "Was it a car or a cat I saw?",
                "Madam, I'm Adam",
                "hello world",
                "",
                "12321",
                "12345",
                "Never odd or even",
                "racecar"
            };

            System.out.println("\n--- Palindrome Checker (OOP Approach) ---\n");
            for (String testString : tests) {
                PalindromeChecker checker = new PalindromeChecker(testString);
                System.out.printf(
                    "Input: \"%s\" -> %s\n",
                    testString,
                    checker.checkPalindrome() ? "Palindrome" : "Not a palindrome"
                );
            }
        } else {
            // Check single input
            PalindromeChecker checker = new PalindromeChecker(input);
            System.out.println("\n" + checker.toString());
        }

        scanner.close();
    }
}

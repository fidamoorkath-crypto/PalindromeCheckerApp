import java.util.Scanner;

public class UseCase12PalindromeCheckerApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string to check (press Enter to use default tests): ");
        String input = scanner.nextLine();

        String[] testStrings = {
            "A man, a plan, a canal: Panama",
            "race car",
            "Was it a car or a cat I saw?",
            "Madam, I'm Adam",
            "hello world",
            "12321",
            "12345",
            "Never odd or even",
            "racecar"
        };

        if (input == null || input.isEmpty()) {
            // Run default tests with both strategies
            System.out.println("\n========== Strategy Pattern Palindrome Checker ==========\n");

            // Test with StackStrategy
            System.out.println("--- Using StackStrategy (Stack Data Structure) ---");
            PalindromeCheckerWithStrategy stackChecker = 
                new PalindromeCheckerWithStrategy(new StackStrategy());
            runTests(stackChecker, testStrings);

            System.out.println("\n--- Using DequeStrategy (Deque Data Structure) ---");
            PalindromeCheckerWithStrategy dequeChecker = 
                new PalindromeCheckerWithStrategy(new DequeStrategy());
            runTests(dequeChecker, testStrings);

            // Demonstrate runtime strategy switching
            System.out.println("\n--- Runtime Strategy Switching Demo ---");
            PalindromeCheckerWithStrategy dynamicChecker = 
                new PalindromeCheckerWithStrategy(new StackStrategy());
            String testInput = "A man, a plan, a canal: Panama";
            
            System.out.printf("Input: \"%s\"\n", testInput);
            System.out.printf("Using %s: %s\n", 
                dynamicChecker.getStrategyName(), 
                dynamicChecker.check(testInput) ? "Palindrome" : "Not a palindrome");
            
            // Switch strategy at runtime
            dynamicChecker.setStrategy(new DequeStrategy());
            System.out.printf("Using %s: %s\n", 
                dynamicChecker.getStrategyName(), 
                dynamicChecker.check(testInput) ? "Palindrome" : "Not a palindrome");

        } else {
            // Single input test with both strategies
            System.out.println("\n========== Strategy Pattern Palindrome Checker ==========\n");
            System.out.printf("Input: \"%s\"\n\n", input);

            PalindromeCheckerWithStrategy stackChecker = 
                new PalindromeCheckerWithStrategy(new StackStrategy());
            System.out.printf("StackStrategy: %s\n", 
                stackChecker.check(input) ? "Palindrome" : "Not a palindrome");

            PalindromeCheckerWithStrategy dequeChecker = 
                new PalindromeCheckerWithStrategy(new DequeStrategy());
            System.out.printf("DequeStrategy: %s\n", 
                dequeChecker.check(input) ? "Palindrome" : "Not a palindrome");
        }

        scanner.close();
    }

    private static void runTests(PalindromeCheckerWithStrategy checker, String[] tests) {
        for (String testStr : tests) {
            System.out.printf("Input: \"%s\" -> %s\n", 
                testStr, 
                checker.check(testStr) ? "Palindrome" : "Not a palindrome");
        }
    }
}

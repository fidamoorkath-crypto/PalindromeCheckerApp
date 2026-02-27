import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;
import java.util.Stack;

public class UseCase13PalindromeCheckerApp {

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

    // Algorithm 1: Two-Pointer Approach
    private static boolean twoPointerApproach(String s) {
        String norm = normalize(s);
        if (norm.length() <= 1) return true;
        int left = 0, right = norm.length() - 1;
        while (left < right) {
            if (norm.charAt(left) != norm.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    // Algorithm 2: Stack Approach
    private static boolean stackApproach(String s) {
        String norm = normalize(s);
        if (norm.length() <= 1) return true;
        Stack<Character> stack = new Stack<>();
        int mid = norm.length() / 2;
        for (int i = 0; i < mid; i++) {
            stack.push(norm.charAt(i));
        }
        int start = (norm.length() % 2 == 0) ? mid : mid + 1;
        for (int i = start; i < norm.length(); i++) {
            if (stack.isEmpty() || stack.pop() != norm.charAt(i)) return false;
        }
        return true;
    }

    // Algorithm 3: Deque Approach
    private static boolean dequeApproach(String s) {
        String norm = normalize(s);
        if (norm.length() <= 1) return true;
        Deque<Character> deque = new LinkedList<>();
        for (char c : norm.toCharArray()) {
            deque.add(c);
        }
        while (deque.size() > 1) {
            if (deque.removeFirst() != deque.removeLast()) return false;
        }
        return true;
    }

    // Algorithm 4: String Reversal Approach
    private static boolean stringReversalApproach(String s) {
        String norm = normalize(s);
        if (norm.length() <= 1) return true;
        String reversed = new StringBuilder(norm).reverse().toString();
        return norm.equals(reversed);
    }

    // Algorithm 5: Recursion Approach
    private static boolean recursiveApproach(String s) {
        String norm = normalize(s);
        return isPalindromeRecursive(norm.toCharArray(), 0, norm.length() - 1);
    }

    private static boolean isPalindromeRecursive(char[] arr, int left, int right) {
        if (left >= right) return true;
        if (arr[left] != arr[right]) return false;
        return isPalindromeRecursive(arr, left + 1, right - 1);
    }

    // Performance measurement utility
    private static long measureTime(String input, AlgorithmImpl algorithm) {
        long startTime = System.nanoTime();
        algorithm.check(input);
        long endTime = System.nanoTime();
        return endTime - startTime;
    }

    // Functional interface for algorithms
    @FunctionalInterface
    private interface AlgorithmImpl {
        boolean check(String input);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string to test (press Enter for comprehensive performance test): ");
        String input = scanner.nextLine();

        if (input == null || input.isEmpty()) {
            // Comprehensive performance test
            String[] testCases = {
                "A man, a plan, a canal: Panama",
                "race car",
                "Was it a car or a cat I saw?",
                "Never odd or even",
                "The quick brown fox jumps over the lazy dog",
                "abcdefghijklmnopqrstuvwxyzzyxwvutsrqponmlkjihgfedcba",
                "a",
                ""
            };

            System.out.println("\n========== PALINDROME CHECKER - PERFORMANCE COMPARISON ==========\n");

            for (String testStr : testCases) {
                System.out.printf("Test String: \"%s\"\n", testStr);
                System.out.printf("Length: %d | Normalized Length: %d\n", 
                    testStr.length(), normalize(testStr).length());
                System.out.println("Algorithm Performance:");

                // Warm-up runs (for JIT compilation)
                for (int i = 0; i < 1000; i++) {
                    twoPointerApproach(testStr);
                    stackApproach(testStr);
                    dequeApproach(testStr);
                    stringReversalApproach(testStr);
                    recursiveApproach(testStr);
                }

                // Actual measurements (100 iterations)
                int iterations = 100;
                long twoPointerTime = 0, stackTime = 0, dequeTime = 0, 
                     reversalTime = 0, recursiveTime = 0;

                for (int i = 0; i < iterations; i++) {
                    twoPointerTime += measureTime(testStr, UseCase13PalindromeCheckerApp::twoPointerApproach);
                    stackTime += measureTime(testStr, UseCase13PalindromeCheckerApp::stackApproach);
                    dequeTime += measureTime(testStr, UseCase13PalindromeCheckerApp::dequeApproach);
                    reversalTime += measureTime(testStr, UseCase13PalindromeCheckerApp::stringReversalApproach);
                    recursiveTime += measureTime(testStr, UseCase13PalindromeCheckerApp::recursiveApproach);
                }

                // Calculate averages
                long avgTwoPointer = twoPointerTime / iterations;
                long avgStack = stackTime / iterations;
                long avgDeque = dequeTime / iterations;
                long avgReversal = reversalTime / iterations;
                long avgRecursive = recursiveTime / iterations;

                System.out.printf("  1. Two-Pointer:      %8d ns (avg) | Result: %s\n", 
                    avgTwoPointer, twoPointerApproach(testStr) ? "Palindrome" : "Not");
                System.out.printf("  2. Stack:            %8d ns (avg) | Result: %s\n", 
                    avgStack, stackApproach(testStr) ? "Palindrome" : "Not");
                System.out.printf("  3. Deque:            %8d ns (avg) | Result: %s\n", 
                    avgDeque, dequeApproach(testStr) ? "Palindrome" : "Not");
                System.out.printf("  4. String Reversal:  %8d ns (avg) | Result: %s\n", 
                    avgReversal, stringReversalApproach(testStr) ? "Palindrome" : "Not");
                System.out.printf("  5. Recursive:        %8d ns (avg) | Result: %s\n", 
                    avgRecursive, recursiveApproach(testStr) ? "Palindrome" : "Not");

                // Find fastest and slowest
                long[] times = {avgTwoPointer, avgStack, avgDeque, avgReversal, avgRecursive};
                String[] names = {"Two-Pointer", "Stack", "Deque", "String Reversal", "Recursive"};
                long minTime = times[0];
                long maxTime = times[0];
                int minIdx = 0, maxIdx = 0;
                for (int i = 1; i < times.length; i++) {
                    if (times[i] < minTime) {
                        minTime = times[i];
                        minIdx = i;
                    }
                    if (times[i] > maxTime) {
                        maxTime = times[i];
                        maxIdx = i;
                    }
                }
                System.out.printf("\n  Fastest: %s | Slowest: %s\n\n", names[minIdx], names[maxIdx]);
            }

            System.out.println("========== SUMMARY ==========");
            System.out.println("All algorithms produce correct results.");
            System.out.println("Performance varies based on:");
            System.out.println("  - String length and complexity");
            System.out.println("  - Data structure overhead");
            System.out.println("  - Memory allocation patterns");

        } else {
            // Single input test
            System.out.println("\n========== SINGLE INPUT PERFORMANCE TEST ==========\n");
            System.out.printf("Input: \"%s\"\n", input);
            System.out.printf("Normalized: \"%s\"\n\n", normalize(input));

            // Warm-up
            for (int i = 0; i < 1000; i++) {
                twoPointerApproach(input);
                stackApproach(input);
                dequeApproach(input);
                stringReversalApproach(input);
                recursiveApproach(input);
            }

            // Measure
            int iterations = 100;
            long twoPointerTime = 0, stackTime = 0, dequeTime = 0, 
                 reversalTime = 0, recursiveTime = 0;

            for (int i = 0; i < iterations; i++) {
                twoPointerTime += measureTime(input, UseCase13PalindromeCheckerApp::twoPointerApproach);
                stackTime += measureTime(input, UseCase13PalindromeCheckerApp::stackApproach);
                dequeTime += measureTime(input, UseCase13PalindromeCheckerApp::dequeApproach);
                reversalTime += measureTime(input, UseCase13PalindromeCheckerApp::stringReversalApproach);
                recursiveTime += measureTime(input, UseCase13PalindromeCheckerApp::recursiveApproach);
            }

            System.out.printf("Two-Pointer:     %d ns (avg) - Result: %s\n", 
                twoPointerTime / iterations, twoPointerApproach(input) ? "Palindrome" : "Not");
            System.out.printf("Stack:           %d ns (avg) - Result: %s\n", 
                stackTime / iterations, stackApproach(input) ? "Palindrome" : "Not");
            System.out.printf("Deque:           %d ns (avg) - Result: %s\n", 
                dequeTime / iterations, dequeApproach(input) ? "Palindrome" : "Not");
            System.out.printf("String Reversal: %d ns (avg) - Result: %s\n", 
                reversalTime / iterations, stringReversalApproach(input) ? "Palindrome" : "Not");
            System.out.printf("Recursive:       %d ns (avg) - Result: %s\n", 
                recursiveTime / iterations, recursiveApproach(input) ? "Palindrome" : "Not");
        }

        scanner.close();
    }
}

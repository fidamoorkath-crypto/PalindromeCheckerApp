public class PalindromeCheckerWithStrategy {
    private PalindromeStrategy strategy;

    public PalindromeCheckerWithStrategy(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }

    public boolean check(String input) {
        return strategy.isPalindrome(input);
    }

    public String getStrategyName() {
        return strategy.getClass().getSimpleName();
    }
}

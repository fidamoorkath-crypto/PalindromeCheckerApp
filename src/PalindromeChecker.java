public class PalindromeChecker {
    private String originalString;
    private String normalizedString;

    public PalindromeChecker(String input) {
        this.originalString = input;
        this.normalizedString = normalize(input);
    }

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

    public boolean checkPalindrome() {
        if (normalizedString.length() <= 1) return true;

        int left = 0, right = normalizedString.length() - 1;
        while (left < right) {
            if (normalizedString.charAt(left) != normalizedString.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public String getOriginalString() {
        return originalString;
    }

    public String getNormalizedString() {
        return normalizedString;
    }

    @Override
    public String toString() {
        return String.format(
            "Original: \"%s\"%nNormalized: \"%s\"%nPalindrome: %s",
            originalString,
            normalizedString,
            checkPalindrome()
        );
    }
}

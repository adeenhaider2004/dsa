// Time Complexity:  O(n) - cleaning + comparison
// Space Complexity: O(n) - cleaned string stored separately

public class ValidPalindromeBrute {

    /**
     * Brute Force: Clean the string (keep only alphanumeric, lowercase),
     * then compare it to its reverse.
     */
    public boolean isPalindrome(String s) {
        // Build a cleaned version with only lowercase alphanumeric characters
        StringBuilder cleaned = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                cleaned.append(Character.toLowerCase(c));
            }
        }

        String cleanStr = cleaned.toString();
        String reversed = cleaned.reverse().toString();

        return cleanStr.equals(reversed); // palindrome check
    }

    public static void main(String[] args) {
        ValidPalindromeBrute sol = new ValidPalindromeBrute();

        System.out.println(sol.isPalindrome("A man, a plan, a canal: Panama")); // Expected: true
        System.out.println(sol.isPalindrome("race a car"));                     // Expected: false
        System.out.println(sol.isPalindrome(" "));                              // Expected: true
    }
}

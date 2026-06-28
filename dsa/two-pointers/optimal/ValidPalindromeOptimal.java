// Time Complexity:  O(n) - single pass with two pointers
// Space Complexity: O(1) - no extra string created

public class ValidPalindromeOptimal {

    /**
     * Optimal: Two-pointer approach directly on the original string.
     * Skip non-alphanumeric characters from both ends and compare in-place.
     * No extra string allocation needed.
     */
    public boolean isPalindrome(String s) {
        int left  = 0;
        int right = s.length() - 1;

        while (left < right) {
            // Skip non-alphanumeric from the left
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            // Skip non-alphanumeric from the right
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            // Compare characters (case-insensitive)
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {
        ValidPalindromeOptimal sol = new ValidPalindromeOptimal();

        System.out.println(sol.isPalindrome("A man, a plan, a canal: Panama")); // Expected: true
        System.out.println(sol.isPalindrome("race a car"));                     // Expected: false
        System.out.println(sol.isPalindrome(" "));                              // Expected: true
    }
}

// Time Complexity:  O(n) - each element swapped at most once
// Space Complexity: O(1) - in-place swap with no extra array

public class ReverseStringOptimal {

    /**
     * Optimal: Two-pointer in-place swap.
     * Left pointer starts at 0, right pointer at end.
     * Swap characters and move pointers toward the center.
     */
    public void reverseString(char[] s) {
        int left  = 0;
        int right = s.length - 1;

        while (left < right) {
            // Swap characters at left and right
            char temp  = s[left];
            s[left]    = s[right];
            s[right]   = temp;

            left++;  // move inward
            right--;
        }
    }

    public static void main(String[] args) {
        ReverseStringOptimal sol = new ReverseStringOptimal();

        char[] s1 = {'h', 'e', 'l', 'l', 'o'};
        sol.reverseString(s1);
        System.out.println(new String(s1)); // Expected: "olleh"

        char[] s2 = {'H', 'a', 'n', 'n', 'a', 'h'};
        sol.reverseString(s2);
        System.out.println(new String(s2)); // Expected: "hannaH"
    }
}

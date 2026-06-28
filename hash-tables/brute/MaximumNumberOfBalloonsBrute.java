// Time Complexity:  O(n) - count each character, then compute instances
// Space Complexity: O(1) - fixed-size character counts

public class MaximumNumberOfBalloonsBrute {

    /**
     * Brute Force: Count each required character manually using if-else,
     * then compute how many "balloon" strings can be formed by floor division.
     * Characters needed: b(1), a(1), l(2), o(2), n(1)
     */
    public int maxNumberOfBalloons(String text) {
        int b = 0, a = 0, l = 0, o = 0, n = 0;

        // Manually tally the characters we need
        for (char c : text.toCharArray()) {
            if      (c == 'b') b++;
            else if (c == 'a') a++;
            else if (c == 'l') l++;
            else if (c == 'o') o++;
            else if (c == 'n') n++;
        }

        // "balloon" needs: b×1, a×1, l×2, o×2, n×1
        // Divide l and o by 2 since each instance of "balloon" needs two
        return Math.min(b, Math.min(a, Math.min(l / 2, Math.min(o / 2, n))));
    }

    public static void main(String[] args) {
        MaximumNumberOfBalloonsBrute sol = new MaximumNumberOfBalloonsBrute();

        System.out.println(sol.maxNumberOfBalloons("nlaebolko"));      // Expected: 1
        System.out.println(sol.maxNumberOfBalloons("loonbalxballpoon")); // Expected: 2
        System.out.println(sol.maxNumberOfBalloons("leetcode"));        // Expected: 0
    }
}

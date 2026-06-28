// Time Complexity:  O(n * m) - nested loops over s and t
// Space Complexity: O(1) - no extra space used

public class IsSubsequenceBrute {

    /**
     * Brute Force: For each character in s, scan t from the beginning to find a match.
     * This redundantly re-scans t for every character in s.
     */
    public boolean isSubsequence(String s, String t) {
        int tStart = 0; // tracks how far we've consumed in t

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            boolean found = false;

            // Scan remaining t for the current character in s
            while (tStart < t.length()) {
                if (t.charAt(tStart) == c) {
                    tStart++;
                    found = true;
                    break;
                }
                tStart++;
            }

            if (!found) return false; // character not found in t
        }

        return true;
    }

    public static void main(String[] args) {
        IsSubsequenceBrute sol = new IsSubsequenceBrute();

        System.out.println(sol.isSubsequence("ace", "abcde")); // Expected: true
        System.out.println(sol.isSubsequence("aec", "abcde")); // Expected: false
    }
}

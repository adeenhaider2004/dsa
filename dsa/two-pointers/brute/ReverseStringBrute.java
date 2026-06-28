// Time Complexity:  O(n) - iterate through half the array
// Space Complexity: O(n) - extra array used before copying back

public class ReverseStringBrute {

    /**
     * Brute Force: Copy characters into a new array in reverse order,
     * then copy them back to the original. Uses O(n) extra space.
     */
    public void reverseString(char[] s) {
        char[] temp = new char[s.length];

        // Fill temp in reverse order
        for (int i = 0; i < s.length; i++) {
            temp[i] = s[s.length - 1 - i];
        }

        // Copy back to original array
        for (int i = 0; i < s.length; i++) {
            s[i] = temp[i];
        }
    }

    public static void main(String[] args) {
        ReverseStringBrute sol = new ReverseStringBrute();

        char[] s1 = {'h', 'e', 'l', 'l', 'o'};
        sol.reverseString(s1);
        System.out.println(new String(s1)); // Expected: "olleh"

        char[] s2 = {'H', 'a', 'n', 'n', 'a', 'h'};
        sol.reverseString(s2);
        System.out.println(new String(s2)); // Expected: "hannaH"
    }
}

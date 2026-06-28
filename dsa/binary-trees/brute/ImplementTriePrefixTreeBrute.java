// Time Complexity:  O(n * L) - insert/search scan array of stored words; L = word length
// Space Complexity: O(n * L) - storing all inserted words

import java.util.ArrayList;
import java.util.List;

public class ImplementTriePrefixTreeBrute {

    /**
     * Brute Force: Store all inserted words in a list.
     * Search and startsWith perform a linear scan — simple but slow for large dictionaries.
     */
    static class Trie {
        private List<String> words;

        public Trie() {
            words = new ArrayList<>();
        }

        // Insert word into the list
        public void insert(String word) {
            words.add(word);
        }

        // Return true if word exists exactly in the list
        public boolean search(String word) {
            return words.contains(word);
        }

        // Return true if any stored word starts with the given prefix
        public boolean startsWith(String prefix) {
            for (String word : words) {
                if (word.startsWith(prefix)) return true;
            }
            return false;
        }
    }

    public static void main(String[] args) {
        Trie trie = new Trie();

        trie.insert("apple");
        System.out.println(trie.search("apple"));   // Expected: true
        System.out.println(trie.search("app"));     // Expected: false
        System.out.println(trie.startsWith("app")); // Expected: true
        trie.insert("app");
        System.out.println(trie.search("app"));     // Expected: true
    }
}

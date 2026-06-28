// Time Complexity:  O(L) per insert/search/startsWith — L = length of word/prefix
// Space Complexity: O(n * L) — n words each stored character by character in TrieNodes

public class ImplementTriePrefixTreeOptimal {

    /**
     * Optimal: Proper Trie (Prefix Tree) using TrieNode with a children array.
     * Each node stores 26 children (one per lowercase letter) and an end-of-word flag.
     * Insert, search, and startsWith all run in O(L) — length of the word.
     */
    static class TrieNode {
        TrieNode[] children = new TrieNode[26]; // 'a' to 'z'
        boolean isEnd = false;                   // marks a complete word
    }

    static class Trie {
        private TrieNode root;

        public Trie() {
            root = new TrieNode(); // root is an empty node
        }

        // Insert a word character by character
        public void insert(String word) {
            TrieNode curr = root;
            for (char c : word.toCharArray()) {
                int idx = c - 'a';
                if (curr.children[idx] == null) {
                    curr.children[idx] = new TrieNode(); // create missing node
                }
                curr = curr.children[idx]; // move down
            }
            curr.isEnd = true; // mark end of word
        }

        // Returns true only if the full word exists
        public boolean search(String word) {
            TrieNode node = findNode(word);
            return node != null && node.isEnd;
        }

        // Returns true if any inserted word starts with prefix
        public boolean startsWith(String prefix) {
            return findNode(prefix) != null;
        }

        // Helper: traverse to the node at the end of the given string
        private TrieNode findNode(String s) {
            TrieNode curr = root;
            for (char c : s.toCharArray()) {
                int idx = c - 'a';
                if (curr.children[idx] == null) return null; // path doesn't exist
                curr = curr.children[idx];
            }
            return curr;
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

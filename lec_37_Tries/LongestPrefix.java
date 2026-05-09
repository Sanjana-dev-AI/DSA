public class LongestPrefix {

    static class Node {
        Node children[] = new Node[26];
        boolean eow = false;

        Node() {
            for (int i = 0; i < 26; i++) {
                children[i] = null;
            }
        }
    }

    public static Node root = new Node();

    // Insert in Trie
    public static void insert(String word) {
        Node curr = root;

        for (int level = 0; level < word.length(); level++) {
            int idx = word.charAt(level) - 'a';

            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }

            curr = curr.children[idx];
        }

        curr.eow = true;
    }

    // Search word
    public static boolean search(String word) {
        Node curr = root;

        for (int level = 0; level < word.length(); level++) {
            int idx = word.charAt(level) - 'a';

            if (curr.children[idx] == null) {
                return false;
            }

            curr = curr.children[idx];
        }

        return curr.eow == true;
    }

    static String ans = "";

    // Longest Word with all prefixes
    public static void longestPrefix(Node root, StringBuilder temp) {

        if (root == null) {
            return;
        }

        for (int i = 0; i < 26; i++) {

            if (root.children[i] != null && root.children[i].eow == true) {

                char ch = (char) (i + 'a');

                temp.append(ch);

                if (temp.length() > ans.length()) {
                    ans = temp.toString();
                }

                longestPrefix(root.children[i], temp);

                // Backtracking
                temp.deleteCharAt(temp.length() - 1);
            }
        }
    }

    public static void main(String args[]) {

        String words[] = {
                "a",
                "banana",
                "app",
                "appl",
                "ap",
                "apply",
                "apple"
        };

        // Insert words
        for (int i = 0; i < words.length; i++) {
            insert(words[i]);
        }

        longestPrefix(root, new StringBuilder(""));

        System.out.println("Longest Word : " + ans);
    }
}
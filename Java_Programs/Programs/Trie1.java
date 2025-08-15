public class Trie1 {

    public static class Node {
        Node[] children;
        boolean eow;

        public Node() {
            children = new Node[26];  // a to z
            for (int i = 0; i < 26; i++) {
                children[i] = null;
            }
            eow = false;
        }
    }

    public static Node root = new Node();

    public static void insert(String word) {
        Node currNode = root;
        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';

            if(currNode.children[index] == null) {
                // add new node
                currNode.children[index] = new Node();
            }
            if (i == word.length() - 1) {
                currNode.children[index].eow = true;
            }

            currNode = currNode.children[index];
        }
    }

    public static boolean Search(String key) {
        Node currNode = root;
        for (int i = 0; i < key.length(); i++) {
            int index = key.charAt(i) - 'a';

            if (currNode.children[index] == null) {
                return false;
            }
            if (i == key.length() - 1 && currNode.children[index].eow == false) {
                return false;
            }

            currNode = currNode.children[index];
        }

        return true;
    }

    public static void main(String[] args) {
        String[] words = {"the", "a", "three", "their", "any"};
        for (int i = 0; i < words.length; i++) {
            insert(words[i]);
        }
        
        System.out.println(Search("their"));
        System.out.println(Search("thor"));
        System.out.println(Search("an"));
    }    
}

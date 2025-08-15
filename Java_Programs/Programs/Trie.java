class Node {
    Node links[] = new Node[26]; // make it instance-level
    int cPre = 0;
    int eWith = 0;
    
    Node() {
        
    }
    
    boolean isKeyContains(char ch) {
        return links[ch - 'a'] != null;
    }
    
    Node get(char ch) {
        return links[ch - 'a'];
    }
    
    void put(char ch, Node node) {
        links[ch - 'a'] = node;
    }
    
    void increaseEnd() {
        eWith++;
    }
    
    void increasePre(){
        cPre++;
    }
    
    void deleteEnd() {
        eWith--;
    }
    
    void deletePre() {
        cPre--;
    }
    
    int getEnd() {
        return eWith;
    }
    
    int getPre() {
        return cPre;
    }
}

public class Trie {
    public static Node root;
    
    Trie() {
        root = new Node();
    }
    
    // Insert a word into Trie
    public void insert(String word) {
        Node node = root;
        for (int i = 0; i < word.length(); i++) {
            if(!node.isKeyContains(word.charAt(i))) {
                node.put(word.charAt(i), new Node());
            }
            node = node.get(word.charAt(i));
            node.increasePre();
        }
        node.increaseEnd();
    }
    
    // Check how many words are Equal to given Word
    public int countWordsEqualTo(String word) {
        Node node = root;
        for (int i = 0; i < word.length(); i++) {
            if (node.isKeyContains(word.charAt(i))) {
                node = node.get(word.charAt(i));
            } else {
                return 0;
            }
        }
        return node.getEnd();
    }
    
    // Check how many words can be start with this words
    public int countWordsStartingWith(String word) {
        Node node = root;
        for (int i = 0; i < word.length(); i++) {
            if (node.isKeyContains(word.charAt(i))) {
                node = node.get(word.charAt(i));
            } else {
                return 0;
            }
        } 
        return node.getPre();
    }
    
    // Remove the given word from root
    public void Erase(String word) {
        Node node = root; 
        for (int i = 0; i < word.length(); i++) {
            if (node.isKeyContains(word.charAt(i))) {
                node = node.get(word.charAt(i));
                node.deletePre();
            } else {
                return;
            }
        }
        node.deleteEnd();
    }
    
    public static void main(String[] args) {
        Trie t = new Trie(); // ✅ initialize Trie (calls constructor and initializes root)
        t.insert("vijay");
        t.insert("vijay");
        t.insert("ravi");
        t.insert("vijayvardhan");
        t.insert("nit");
        t.insert("nitmz");
        
        System.out.println(t.countWordsEqualTo("vijay"));
        System.out.println(t.countWordsEqualTo("vijayvardhan"));
        System.out.println(t.countWordsEqualTo("nit"));
        System.out.println(t.countWordsEqualTo("ravi"));
        
        System.out.println();
        
        System.out.println(t.countWordsStartingWith("nit"));
        System.out.println(t.countWordsStartingWith("vijay"));
        
        System.out.println();
        
        t.Erase("vijay");
        t.Erase("nit");
        
        System.out.println(t.countWordsStartingWith("nit"));
        System.out.println(t.countWordsStartingWith("vijay"));
        
        
    }
}
package Practice_Questions;

import java.util.LinkedList;
import java.util.Queue;

public class BinaryTreeTraversal {

    public BinaryTreeTraversal() {

    }

    private static class Node {
        int value;
        Node left;
        Node right;
        private int height;

        public Node(int value) {
            this.value = value;
        }
        public int getValue() {
            return value;
        }
    }

    private Node root;

    public int rootValue() {
        return root.value;
    }

    public int height(Node node) {
        if (node == null) {
            return -1;
        }
        return node.height;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public void insert(int value) {
        root = insert(value, root);
    }

    private Node insert(int value, Node node) {
        if (node == null) {
            node = new Node(value);
            return node;
        }

        if (value < node.value) {
            node.left = insert(value, node.left);
        }

        if (value > node.value) {
            node.right = insert(value, node.right);
        }

        node.height = Math.max(height(node.left), height(node.right)) + 1;

        return node;
    }

    public static void BTT() {
        
    }

    private static void BTT(Node root) {
        LinkedList link = new LinkedList<>();

        Queue num = new LinkedList<>();

        if (root == null) {
            return;
        }

        if (root != null) {
            link.add(root.value);
            num.add(root.left.value);
            num.add(root.right.value);
        }
    }
}

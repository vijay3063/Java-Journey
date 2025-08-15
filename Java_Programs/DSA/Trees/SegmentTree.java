class SegmentTree {

    public static void main(String[] args) {
        int[] arr = {3, 8, 6, 7, -2, -8, 4, 9};

        SegmentTree tree = new SegmentTree(arr);
        tree.prettyDisplay();
        tree.display();
        System.out.println(tree.query(2,6));
        System.out.println(tree.query(0,7));

        tree.update(3, 14);
        tree.prettyDisplay();
        System.out.println(tree.query(0,7));

    }

    private static class Node {
        int data;
        int startInterval;
        int endInterval;
        Node left;
        Node right;

        public Node (int startInterval, int endTnterval) {
            this.startInterval = startInterval;
            this.endInterval = endTnterval;
        }
    }

    Node root;

    public SegmentTree(int[] arr) {
        // creat a tree using this arr
        this.root = constructTree(arr, 0, arr.length - 1);
    }

    private Node constructTree(int[] arr, int start, int end) {
        if(start == end) {
            // leaf node
            Node leaf = new Node(start, end);
            leaf.data = arr[start];
            return leaf;
        }   

        // creat new node with index you are at
        Node node = new Node(start, end);

        int mid = (start + end) / 2;

        node.left = this.constructTree(arr, start, mid);
        node.right = this.constructTree(arr, mid+1, end);

        node.data = node.left.data + node.right.data;

        return node;
    }

    public void prettyDisplay() {
        prettyDisplay(root, 0);
    }

    private void prettyDisplay(Node node, int level) {
        if (node == null) return;

        prettyDisplay(node.right, level+1);

        if (level != 0) {
            for (int i = 0; i < level - 1; i++) {
                System.out.print("|\t");
            }
            System.out.println("|------>" + node.data);
        } else {
            System.out.println(node.data);
        }

        prettyDisplay(node.left, level+1);
    }

    public void display() {
        display(this.root);
    }

    private void display(Node node) {
        String str = "";

        if(node.left != null) {
            str = str + "Interval=[" + node.left.startInterval + "-" + node.left.endInterval +"] and data: " + node.left.data + " = > ";
        } else {
            str = str + "No left child";
        }

        // for current node
        str = str + "Interval=[" + node.startInterval + "-" + node.endInterval +"] and data: " + node.data + " <= ";

        if(node.right != null) {
            str = str + "Interval=[" + node.right.startInterval + "-" + node.right.endInterval +"] and data: " + node.right.data;
        } else {
            str = str + "No Right child";
        }


        System.out.println(str + '\n');

        // call recursion
        if(node.left != null) {
            display(node.left);
        }

        if(node.right != null) {
            display(node.right);
        }

    }


    // query
    public int query(int qsi, int qei) {
        return query(this.root, qsi, qei);
    }

    private int query(Node node, int qsi, int qei) {

        if(node.startInterval >= qsi && node.endInterval <= qei) {
            // all the nodes are lying inside the query
            return node.data;
        } else if (node.startInterval > qei || node.endInterval < qsi) {
            // noone of the node this lying inside this query
            return 0;
        } else {
            // Overlapping case
            return this.query(node.left, qsi, qei) + this.query(node.right, qsi, qei);
        }
    }


    // Update 
    public void update(int index, int newValue) {
        this.root.data = update(root, index, newValue);
    }

    public int update (Node node,int index, int newValue) {
        if (index >= node.startInterval && index <= node.endInterval) {
            if (index == node.startInterval && index == node.endInterval) {
                node.data = newValue;
                return node.data;
            } else {
                int leftAns = update(node.left, index, newValue);
                int rightAns = update(node.right, index, newValue);
                node.data = leftAns + rightAns;
                return node.data;
            }
        }
        return node.data;
    }
    
    
}


package doublyLinkedList;

public class DLL {


    private Node head;

    public void insertFirst(int value) {
        Node node = new Node(value);
        node.next = head;
        node.prev = null;
        if( head != null) {
            head.prev = node;
        }
        head = node;
    }

    public void insertLast(int val) {
        Node node = new Node(val);
        Node last = head;

        node.next = null;

        if(head == null) {
            node.prev = null;
            head = node;
            return;
        }

        while (last.next != null) {
            last = last.next;
        }
        last.next = node;
        node.prev = last;
        return;
    }

    public void insertBeyond(int value, int afterThis) {
        Node val = new Node(value);
        Node node = head;

        if(head == null) {
            insertFirst(value);
            return;
        }

        while (node.value != afterThis) {
            node = node.next;
            if(node == null) {
                break;
            }
        }

        if(node == null) {
            System.out.println(afterThis + " does not exist.");
            return;
        }

        val.prev = node;
        val.next = node.next;
        node.next = val;
        if(val.next != null) {
            val.next.prev = val;
        }
    }

    public void display() {
        Node node = head;
        Node last = null;
        while( node != null) {
            System.out.print(node.value + " <--> " );
            last = node;
            node = node.next;
        }
        System.out.print("End");
        System.out.println();
    }

    public void displayRev() {
        Node node = head;
        Node last = null;
        while( node != null) {
            last = node;
            node = node.next;
        }

        while (last != null) {
            System.out.print(last.value + " <--> ");
            last = last.prev;
        }
        System.out.print("Start");
        System.out.println();
    }
    

    private class Node {
        int value;
        Node next;
        Node prev;

        public Node(int value) {
            this.value = value;
        }

        public Node(int val, Node nexy, Node prev) {
            this.value = value;
            this.next = next;
            this.prev = prev;
        }
    }
}

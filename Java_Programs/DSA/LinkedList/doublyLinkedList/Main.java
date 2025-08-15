package doublyLinkedList;

public class Main {
    public static void main(String[] args) {
        DLL list = new DLL();

        list.insertFirst(3);
        list.insertFirst(5);
        list.insertFirst(9);
        list.insertFirst(14);
        list.insertFirst(28);
        list.insertFirst(45);
        list.insertFirst(87);
        list.insertFirst(90);

        list.insertLast(100);

        list.insertBeyond(200, 100);

        list.display();
        list.displayRev();
    }
}

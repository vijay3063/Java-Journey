package circularLinkedList;

public class Main {
    public static void main(String[] args) {
        CLL list = new CLL();
         
        list.insert(1);
        list.insert(2);
        list.insert(3);
        list.insert(4);
        list.insert(5);
        list.insert(6);
        // lisCll.insert(2);

        list.display();

        list.delete(6);

        list.display();
    }

}

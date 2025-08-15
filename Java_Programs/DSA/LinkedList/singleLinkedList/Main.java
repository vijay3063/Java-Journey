package singleLinkedList;

public class Main {
    public static void main(String[] args) {
        SLL list = new SLL();
        // for( int i = 0; i <= 5; i++) {
        //     list.insertFirst(i);
        // }
        list.insertFirst(3);
        list.insertFirst(5);
        list.insertFirst(9);
        list.insertFirst(14);
        list.insertFirst(28);
        list.insertFirst(45);
        list.insertFirst(87);
        list.insertFirst(90);
        list.display();

        list.insertLast(99);
        list.display();
        
        list.deleteFirst();
        list.display();

        list.deleteLast();
        list.display();
        System.out.println(list.size());

        list.delete(2);
        list.display();
        System.out.println(list.size());

        System.out.println(list.find(9));


        list.insertRec(88, 2);
        list.display();
        
    }
}

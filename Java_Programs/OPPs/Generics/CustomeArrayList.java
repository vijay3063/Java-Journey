package Generics;

import java.util.ArrayList;
import java.util.Arrays;

public class CustomeArrayList {

    private int[] data;
    private static int DEFAULT_SIZE = 10;
    private int size = 0;

    public CustomeArrayList() {
        this.data = new int[DEFAULT_SIZE];
    }

    public void add(int num) {
        if (isFull()) {
            resize();
        }
        data[size++] = num;
    }

    private boolean isFull() {
        return size == data.length;
    }

    private void resize() {
        int[] temp = new int[data.length * 2];

        // copy the current items in the array
        for (int i = 0; i < data.length; i++) {
            temp[i] = data[i];
        }

        data = temp;
    }

    public int remove() {
        int remove = data[--size];
        return remove;
    }

    public int get(int index) {
        return data[index];
    }

    public int size() {
        return size;
    }

    public void set(int index, int value) {
        data[index] = value;
    }

    @Override
    public String toString() {
        return "CustomeArrayList   {" + " data = " + Arrays.toString(data) + ", size = " + size + " }"; 
    }

    public static void main(String[] args) {
        CustomeArrayList list = new CustomeArrayList();
        // list.add(1);
        // list.add(2);
        // list.add(3);

        for ( int i = 0; i <= 10; i++) {
            list.add(2 * i);
        }


        System.out.println(list);

        ArrayList<String> list2 = new ArrayList<>();
        list2.add("904954.39403904");

    }
}


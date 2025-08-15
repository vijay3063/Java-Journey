package Generics;

import java.util.ArrayList;
import java.util.Arrays;

public class CustomeGenArrayList<T> {

    private Object[] data;
    private static int DEFAULT_SIZE = 10;
    private int size = 0;

    public CustomeGenArrayList() {
        this.data = new Object[DEFAULT_SIZE];
    }

    public void add(T num) {
        if (isFull()) {
            resize();
        }
        data[size++] = num;
    }

    private boolean isFull() {
        return size == data.length;
    }

    private void resize() {
        Object[] temp = new Object[data.length * 2];

        // copy the current items in the array
        for (int i = 0; i < data.length; i++) {
            temp[i] = data[i];
        }

        data = temp;
    }

    public T remove() {
        T remove = (T)(data[--size]);
        return remove;
    }

    public T get(int index) {
        return (T)(data[index]);
    }

    public int size() {
        return size;
    }

    public void set(int index, T value) {
        data[index] = value;
    }

    @Override
    public String toString() {
        return "CustomeGenArrayList   {" + " data = " + Arrays.toString(data) + ", size = " + size + " }"; 
    }

    public static void main(String[] args) {
        CustomeGenArrayList list = new CustomeGenArrayList();
        // list.add(1);
        // list.add(2);
        // list.add(3);

        // for ( int i = 0; i <= 10; i++) {
        //     list.add(2 * i);
        // }


        // System.out.println(list);

        // ArrayList<String> list2 = new ArrayList<>();
        // list2.add("904954.39403904");

        CustomeGenArrayList<Integer> list3 = new CustomeGenArrayList<>();
        list3.add(34);

        System.out.println(list3);
    }
}
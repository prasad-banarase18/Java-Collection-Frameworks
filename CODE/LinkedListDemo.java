import java.util.LinkedList;

public class LinkedListDemo {

    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<>();

        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");

        System.out.println(list); // Output: [A, B, C, D]
    }
}
/*
 * Definition:
 * 
 * LinkedList is a linear data structure from the Java Collections
 * Framework (in the java.util package) where elements (nodes)
 * are connected via references (or pointers).
 * 
 * Unlike ArrayList, elements in a LinkedList are not stored
 * in contiguous memory locations.
 */

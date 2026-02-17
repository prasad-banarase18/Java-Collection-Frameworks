import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetStringExample {
    public static void main(String[] args) {

        SortedSet<String> names = new TreeSet<>();

        names.add("Ravi");
        names.add("Amit");
        names.add("Suresh");
        names.add("Neha");
        names.add("Amit"); //
        System.out.println("Sorted Names: " + names);

        System.out.println("First Name: " + names.first());

        System.out.println("Last Name: " + names.last());

        System.out.println("SubSet: " + names.subSet("Amit", "Suresh"));
    }
}
/*Sorted Names: [Amit, Neha, Ravi, Suresh]
First Name: Amit
Last Name: Suresh
SubSet: [Amit, Neha, Ravi] */
/*Definition
 * SortedSet is an interface that maintains elements
 * in sorted order and does not allow duplicate values.
 */

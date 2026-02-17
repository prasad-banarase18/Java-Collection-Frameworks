import java.util.LinkedHashSet;

public class LinkedHashSetDemo {
    public static void main(String[] args) {

        LinkedHashSet<String> set = new LinkedHashSet<>();

        set.add("Apple");
        set.add("Banana");
        set.add("Apple");

        System.out.println(set);
    }
}

/*
 * Output:
 * [Apple, Banana]
 */
/*
 * Definition:
 * LinkedHashSet is a class that maintains insertion order
 * and does not allow duplicate elements.
 */

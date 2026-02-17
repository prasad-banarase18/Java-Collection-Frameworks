import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {

        HashSet<String> set = new HashSet<>();

        set.add("Apple");
        set.add("Banana");
        set.add("Apple"); // Duplicate

        System.out.println(set);
    }
}

/*
 * Output:
 * [Apple, Banana] // Order may vary
 */
/*
 * Definition:
 * HashSet is a class in java.util package that implements Set interface.
 * It does not allow duplicate elements and does not maintain insertion order.
 */
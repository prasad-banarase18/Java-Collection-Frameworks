import java.util.TreeMap;

public class TreeMapDemo {
    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();

        map.put(3, "C");
        map.put(1, "A");
        map.put(2, "B");

        System.out.println(map);
    }
}

/*
 * Output:
 * {1=A, 2=B, 3=C}
 */
/*
 * Definition:
 * TreeMap stores key-value pairs in sorted order of keys.
 */
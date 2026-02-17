import java.util.LinkedHashMap;

public class LinkedHashMapDemo {
    public static void main(String[] args) {

        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        map.put(1, "Apple");
        map.put(2, "Banana");

        System.out.println(map);
    }
}

/*
 * Output:
 * {1=Apple, 2=Banana}
 */
/*
 * Definition:
 * LinkedHashMap maintains insertion order of key-value pairs.
 */

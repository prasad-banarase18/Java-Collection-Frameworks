import java.util.HashMap;

public class HashMapDemo {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(1, "Mango");

        System.out.println(map);
    }
}

/*
 * Output:
 * {1=Mango, 2=Banana}
 */
/*
 * Definition:
 * HashMap stores key-value pairs.
 * It does not allow duplicate keys and does not maintain order.
 */

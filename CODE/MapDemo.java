import java.util.Map;
import java.util.HashMap;

public class MapDemo {
    public static void main(String[] args) {

        Map<Integer, String> map = new HashMap<>();

        map.put(101, "Java");
        map.put(102, "Python");

        System.out.println(map);
        System.out.println(map.get(101));
    }
}

/*
 * Definition:
 * Map is an interface in the java.util package that stores
 * data in key–value pairs. Keys must be unique,
 * but values can be duplicated.
 */

/*
 * Output:
 * {101=Java, 102=Python}
 * Java
 */

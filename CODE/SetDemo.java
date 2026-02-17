import java.util.Set;
import java.util.HashSet;

public class SetDemo {

    public static void main(String[] args) {

        Set<String> countries = new HashSet<>();

        countries.add("India");
        countries.add("USA");
        countries.add("India"); // duplicate

        System.out.println(countries); // Output:[USA, India]
    }
}
/*
 * Definition:
 * A Set is a collection that does NOT allow duplicate elements
 * (it allows only unique elements) and does not guarantee order
 * except in ordered implementations.
 */

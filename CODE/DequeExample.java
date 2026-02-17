import java.util.Deque;
import java.util.ArrayDeque;

public class DequeExample {
    public static void main(String[] args) {

        Deque<String> deque = new ArrayDeque<>();

        deque.add("Java");
        deque.add("Python");

        deque.addFirst("C++");

        deque.addLast("JavaScript");

        System.out.println("Deque elements: " + deque);

        System.out.println("First element: " + deque.getFirst());

        System.out.println("Last element: " + deque.getLast());
        deque.removeFirst();
        deque.removeLast();

        System.out.println("Deque after removal: " + deque);
    }
}
/*Output:Deque elements: [C++, Java, Python, JavaScript]
First element: C++
Last element: JavaScript
Deque after removal: [Java, Python]*/
/*Definition
 * Deque (Double Ended Queue) is an interface in java.util package.
 * It allows insertion and deletion of elements from both front and rear.
 */

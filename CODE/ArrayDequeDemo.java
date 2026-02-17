import java.util.ArrayDeque;

public class ArrayDequeDemo {
    public static void main(String[] args) {

        ArrayDeque<String> dq = new ArrayDeque<>();

        dq.add("One");
        dq.add("Two");

        System.out.println(dq);
    }
}

/*
 * Output:
 * [One, Two]
 */
/*
 * Definition:
 * ArrayDeque is a resizable array implementation of Deque.
 * It can work as both Stack and Queue.
 */

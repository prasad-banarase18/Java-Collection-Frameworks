import java.util.Queue;
import java.util.LinkedList;

public class QueueDemo {
    public static void main(String[] args) {

        Queue<String> queue = new LinkedList<>();

        queue.add("A");
        queue.add("B");
        queue.add("C");

        System.out.println(queue.poll());
    }
}

/*
 * Output:
 * A
 */
/*
 * Definition:
 * Queue is an interface that follows FIFO (First In First Out) principle.
 */

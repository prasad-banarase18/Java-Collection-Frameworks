
import java.util.Stack;
public class StackExample {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();

        //push(item) : Adds an element to the top of the stack
        stack.push("1st Element");
        stack.push("2nd Element");
        stack.push("3rd Element");
        stack.push("4th Element");

        //pop() : Removes and returns the top element
        System.out.println(stack.pop()); // Outputs: 4th Element

        //peek() : Returns the top element without removing it
        System.out.println(stack.peek()); // Outputs: 3rd Element

        // isEmpty() : Checks if the stack is empty
        System.out.println(stack.isEmpty()); //Output : false
    }
}
/* Definition A Stack is a linear data structure that follows the LIFO (Last In, First Out) principle.
In a stack, insertion and deletion of elements take place only at one end called the TOP.
The main operations are push (insert), pop (delete), and peek (view top element).*/

	



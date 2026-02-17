import java.util.Vector;

public class VectorDemo {
	public static void main(String[]args) {
	Vector<String> vector=new  Vector<>();

	vector.add("Apple");
	vector.add("Banana");
	vector.add("cherry");
	System.out.println(" vector of Elements"+vector);
	vector.remove(1);
	System.out.println("vector Elements:"+vector);
	System.out.println("Element at index 0:"+vector.get(0));
		
		
	}

}
/*
Output:
Vector of Elements: [Apple, Banana, Cherry]
Vector Elements: [Apple, Cherry]
Element at index 0: Apple
*/


/*
Definition:
Vector is a class in the java.util package that implements
the List interface. It is a dynamic array that can grow
or shrink automatically. It maintains insertion order,
allows duplicate elements, and is synchronized
(thread-safe).
*/


import java.util.ArrayList;
public class ArrayListDemo {
	public static void main (String[]args) {
		ArrayList<Integer>marks=new ArrayList<>();
		marks.add(85);
		marks.add(90);
		marks.add(75);
		System.out.println(marks);//Output:[85, 90, 75]
		
		
	}
}

/*
ArrayList is a part of Java's Collection Framework in the java.util package.
It is a resizable array – unlike regular arrays, which have a fixed size,
an ArrayList can grow or shrink dynamically.
It maintains insertion order, allows duplicate elements,
and provides random access like arrays.
*/



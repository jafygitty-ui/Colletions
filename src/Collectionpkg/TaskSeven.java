package Collectionpkg;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TaskSeven {

	public static void main(String[] args) {
		List<Integer> li=new ArrayList<Integer>();
		li.add(1);
		li.add(2);
		li.add(3);
		li.add(5);
		li.add(8);
		li.add(90);
		System.out.println(li);
		Collections.sort(li);
		System.out.print("LIST IN ASCENDING ORDER:");
		System.out.println(li);
		Collections.reverse(li);
		System.out.print("LIST IN DESCENDING ORDER:");
		System.out.println(li);

	}

}

package Collectionpkg;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class TaskNine {

	public static void main(String[] args) {
		ArrayList<TaskNineone> li=new ArrayList<>();
		li.add(new TaskNineone(1,"JAFFRIN FARHAN C",20188));
		li.add(new TaskNineone(2,"RAHUL TRIPATHY",20100));
		li.add(new TaskNineone(3,"VIRENDER SEHWAG",20000));
		 System.out.println("--- Sorted by Name (A-Z) ---");
	        Collections.sort(li, new Comparator<TaskNineone>() {
	            @Override
	            public int compare(TaskNineone e1, TaskNineone e2) {
	                return e1.names.compareTo(e2.names);
	            }
	        });
	        li.forEach(System.out::println);
	        System.out.println("\n--- Sorted by Salary (Descending) ---");
	       li.sort((e1, e2) -> Integer.compare(e2.salarys, e1.salarys)); 
	       li.forEach(System.out::println);
	
	
	}

}

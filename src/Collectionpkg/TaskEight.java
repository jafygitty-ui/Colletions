package Collectionpkg;

import java.util.ArrayList;
import java.util.Collections;

public class TaskEight{
	public static void main(String[] args) {
ArrayList<TaskEightone> li=new ArrayList<>();
li.add(new TaskEightone(1,"JAFFRIN FARHAN C",20188));
li.add(new TaskEightone(2,"RAHUL TRIPATHY",20100));
li.add(new TaskEightone(3,"VIRENDER SEHWAG",20000));
Collections.sort(li);
System.out.println("Employees sorted by Salary (Ascending):");
for (TaskEightone emp : li) {
    System.out.println(emp);}

   
    
    
    
    
    
    
    
	}

}
	
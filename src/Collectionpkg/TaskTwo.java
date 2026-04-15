package Collectionpkg;

import java.util.ArrayList;
import java.util.List;

public class TaskTwo {

	public static void main(String[] args) {
		List<Integer> li=new ArrayList<Integer>();
		for(int i=1;i<=10;i++)
		{
			li.add(i);
		}
		System.out.println(li);
       for(int i=0;i<li.size();i++)
       {
    	   if(li.get(i)%2==0)
    		   li.remove(i);
    	   
       }
	System.out.println(li);
	}

}

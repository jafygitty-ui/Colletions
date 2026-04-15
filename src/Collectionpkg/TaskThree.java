package Collectionpkg;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class TaskThree {

	public static void main(String[] args) {
		Scanner r=new Scanner(System.in);
		List<String> al=new ArrayList<String>();
		for(int i=1;i<=10;i++)
		{
			al.add(r.next());
		}
       
        	System.out.println(al);
        
	Set<String> hs=new HashSet<String>();
	for (int i=0;i<al.size();i++)
	{
		
		hs.add(al.get(i));
	}
	System.out.println(hs);
	r.close();
	}

}

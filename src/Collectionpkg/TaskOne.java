package Collectionpkg;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class TaskOne {

	public static void main(String[] args) {
		Scanner r=new Scanner(System.in);
	List<String> list=new ArrayList<String>();
	for(int i=0;i<5;i++)
	list.add(r.next());
	for(int k=0;k<5;k++)
	System.out.println(list.get(k));
	System.out.println(list.size());
    r.close();
	}

}

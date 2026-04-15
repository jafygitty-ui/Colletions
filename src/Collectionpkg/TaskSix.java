package Collectionpkg;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class TaskSix {

	public static void main(String[] args) {
	Scanner r=new Scanner(System.in);
	String sentence=r.nextLine();
	Map<String,Integer> map=new HashMap<String,Integer>();
		String sentences[]=sentence.split(" ");
		for (String sss:sentences) {
			if( map.containsKey(sss)){
				map.put(sss,map.get(sss)+1);
			}else {
				map.put(sss, 1);
				
			}
		}
 	  System.out.print(map); 
	}

}

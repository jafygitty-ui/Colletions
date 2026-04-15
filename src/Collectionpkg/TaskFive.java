package Collectionpkg;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class TaskFive {

	public static void main(String[] args) {
		Map<String,Integer>mar=new HashMap<String,Integer>();
		mar.put("KAUSHIK", 100);
		mar.put("AKEALHOSSEIN",60);
		mar.put("RUTURAJ GAIKWAD",73);
		mar.put("MS DHONI",100);
		mar.put("GAUTAM GAMBHIR",99);
		Set<String> s=mar.keySet();
		System.out.println(s);
		System.out.println(mar.get("MS DHONI"));
		for (String sg:s) {
			
			if(mar.get(sg)>75)
			{
				System.out.println(sg);
			}
			
		}

	}

}

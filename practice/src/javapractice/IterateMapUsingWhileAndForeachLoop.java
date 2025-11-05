package javapractice;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class IterateMapUsingWhileAndForeachLoop {

	public static void main(String[] args) {

		HashMap<Integer, String> map=new HashMap<>();
		map.put(1, "shivam");
		map.put(2, "shanu");
		map.put(3, "annu");
		map.put(4, "kiara");
		
		System.out.println(map.size());
		System.out.println(map.get(3));
		
		System.out.println("While loop:");
		
		Iterator itr=map.entrySet().iterator();
		while(itr.hasNext())
		{
			Map.Entry ent=(Map.Entry) itr.next();
			System.out.println(ent.getKey()+" "+ent.getValue());
		}
		
		System.out.println("Foreach loop:");
		for(Map.Entry ent:map.entrySet())
		{
			System.out.println(ent.getKey()+" "+ent.getValue());
		}
	}

}

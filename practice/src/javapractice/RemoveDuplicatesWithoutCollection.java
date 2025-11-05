package javapractice;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class RemoveDuplicatesWithoutCollection {

	public static void main(String[] args) {

		int n[]= {2,5,4,5,4,3,6,7,8,6};
		HashMap<Integer, Integer> map=new HashMap<Integer,Integer>();
		
		for(Integer d:n)
		{
			if(map.containsKey(d))
			{
				map.put(d, map.get(d)+1);
			}
			else
			{
				map.put(d, 1);
			}
		}
		
		Set<Entry<Integer,Integer>> set=map.entrySet();
		for(Entry<Integer,Integer> ent:set)
		{
			if(ent.getValue()==1)
			{
				System.out.print(ent.getKey()+" ");
			}
		}
	}

}

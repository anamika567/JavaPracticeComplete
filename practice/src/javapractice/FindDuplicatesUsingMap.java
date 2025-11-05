package javapractice;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class FindDuplicatesUsingMap {

	public static void main(String[] args) {

		String s="testdataa";
		char ar[]=s.toCharArray();
		LinkedHashMap<Character, Integer> map=new LinkedHashMap<Character, Integer>();
		for(Character c:ar)
		{
			if(map.containsKey(c))
			{
				map.put(c, map.get(c)+1);
			}
			
			else
			{
				map.put(c, 1);
			}
		}
		
		Set<Entry<Character, Integer>> set=map.entrySet();
		for(Map.Entry<Character,Integer> ent:set)
		{
			if(ent.getValue()>1)
			{
				System.out.println(ent.getKey()+" = "+ent.getValue());
			}
		}
		
		
	}

}

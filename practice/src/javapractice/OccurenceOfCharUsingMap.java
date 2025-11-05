package javapractice;

import java.util.HashMap;
import java.util.Map;

public class OccurenceOfCharUsingMap {

	public static void main(String[] args) {

		String s="anamika";
		char ch[]=s.toCharArray();
		HashMap<Character, Integer> map=new HashMap<Character,Integer>();
		for(Character c:ch)
		{
			if(map.containsKey(c))
			{
				int count=map.get(c);
				map.put(c, count+1);
			}
			else
			{
				map.put(c, 1);
	    	}
			
		}
		
		System.out.println(map);
		
		// Print using foreach loop
		for(Map.Entry ent:map.entrySet())
		{
			System.out.println(ent.getKey()+" = "+ent.getValue());
		}
	}

}

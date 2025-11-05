package javapractice;

import java.util.HashMap;

public class OccurenceOfWordUsingMap {

	public static void main(String[] args) {

		String s="Hello welcome to india Hello to india ";
		String st[]=s.split(" ");
		HashMap<String , Integer> map=new HashMap<String , Integer>();
		for(String w:st)
		{
			if(map.containsKey(w))
			{
				int count=map.get(w);
				map.put(w, count+1);
			}
			else
			{
				map.put(w, 1);
			}
		}
		
		System.out.println(map);
		
		
		
	}

}

package javapractice;

import java.util.HashMap;

public class OccurenceOfNumberUsingMap {

	public static void main(String[] args) {

		int n[]= {20,40,50,20,40,32,10,32,10};
		HashMap<Integer, Integer> map=new HashMap<Integer,Integer>();
		for(Integer d:n)
		{
			if(map.containsKey(d))
			{
				int count=map.get(d);
				map.put(d, count+1);
			}
			else
			{
				map.put(d, 1);
			}
		}
		System.out.println(map);
	}

}

package javapractice;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicatesFromArrayList {

	public static void main(String[] args) {

		ArrayList<Integer> list=new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(10);
		list.add(20);
		list.add(50);
		list.add(80);
		list.add(70);
		
		ArrayList<Integer> newList=new ArrayList<>();
		for(Integer ele:list)
		{
			if(!newList.contains(ele))
			{
				newList.add(ele);
			}
		}
		System.out.println(newList);
		
		// by using Set
		Set<Integer> set=new LinkedHashSet<Integer>(list);
		for(Integer obj:set)
		{
			System.out.print(obj+" ");
		}
	}

}

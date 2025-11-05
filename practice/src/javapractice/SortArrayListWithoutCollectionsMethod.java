package javapractice;

import java.util.ArrayList;
import java.util.TreeSet;

public class SortArrayListWithoutCollectionsMethod {

	public static void main(String[] args) {

		ArrayList<Integer> list=new ArrayList<>();
		list.add(20);
		list.add(10);
		list.add(50);
		list.add(40);
		list.add(70);
		
		for(int i=0;i<list.size();i++)
		{
			for(int j=list.size()-1;j>i;j--)
			{
				if(list.get(i)>list.get(j))
				{
					int temp=list.get(i);
					list.set(i, list.get(j));
					list.set(j, temp);
				}
			}	
		}
		
		for(Integer i:list) 
		{
			System.out.print(i+" ");
		}
		
		// or using treeset
		// but it will remove the duplicates also
		
//		TreeSet<Integer> set=new TreeSet<>(list);
//		System.out.println(set);

	}

}

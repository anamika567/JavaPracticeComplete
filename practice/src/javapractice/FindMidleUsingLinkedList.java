package javapractice;

import java.util.Collections;
import java.util.LinkedList;

public class FindMidleUsingLinkedList {

	public static void main(String[] args) {

		LinkedList<Integer> list=new LinkedList<>();
		list.add(20);
		list.add(14);
		list.add(30);
		list.add(10);
		list.add(45);
		//list.add(78);
		
		// or
//		int count=list.size();
//		System.out.println(list.get(count/2));
//	
		
		int count=list.size();
		if(count%2==0)
		{
			for(int i=(count/2)-1;i<=count/2;i++)
			{
				System.out.println(list.get(i));
			}
		
		}
		else 
		{
			for(int i=count/2;i<=count/2;i++)
		   {
			System.out.println(list.get(i));
		   }
			
		}	
	
	}

}

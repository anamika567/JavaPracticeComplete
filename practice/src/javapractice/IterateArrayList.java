package javapractice;

import java.util.ArrayList;
import java.util.Iterator;

public class IterateArrayList {

	public static void main(String[] args) {

		ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(80);
        list.add(30);
        list.add(40);
        list.add(60);
        list.add(70);
        
        System.out.println(list.size());
        System.out.println("While Loop:");
        Iterator<Integer> itr = list.iterator();
        while(itr.hasNext()) 
        {
            System.out.println(itr.next());
        }
        System.out.println("Advanced For Loop:");
        for(Object obj : list) 
        {
            System.out.println(obj);
        }
        System.out.println("For Loop:");
        for(int i=0;i<list.size(); i++) 
        {
            System.out.println(list.get(i));
        }
	}

}

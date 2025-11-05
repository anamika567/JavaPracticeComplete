package javapractice;

import java.util.ArrayList;
import java.util.Collections;

public class SortArrayListAndPrintReverseAlso {

	public static void main(String[] args) {

		ArrayList<Integer> list=new ArrayList<Integer>();
		list.add(10);
		list.add(25);
		list.add(22);
		list.add(88);
		list.add(15);
		list.add(20);
		
		Collections.sort(list);
		System.out.println(list);
		
		Collections.sort(list,Collections.reverseOrder());
		System.out.println(list);

		
	}

}

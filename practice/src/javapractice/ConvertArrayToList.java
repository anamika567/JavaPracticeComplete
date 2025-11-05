package javapractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class ConvertArrayToList {

	public static void main(String[] args) {

		// 1: using Arrays.asList() method
		String s[]= {"hello","hi","bye","welcome"};
		ArrayList<String> list1=new ArrayList<String>(Arrays.asList(s));
		System.out.println(list1);
		
		// 2: using Collections.addAll() method
		ArrayList<String> list2=new ArrayList<String>();
		Collections.addAll(list2, s);
		System.out.println(list2);
		
		// 3: using ArrayList.addAll() method
        ArrayList<String> list = new ArrayList<String>();
        list.addAll(Arrays.asList(s));
        System.out.println(list);
		
	}

}

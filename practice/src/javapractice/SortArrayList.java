package javapractice;

import java.util.ArrayList;
import java.util.Arrays;

public class SortArrayList {

	public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("JAVA");
        list.add("JEE");
        list.add("JSP");
        list.add("SERVLETS");
        list.add("STRUTS");
 
        System.out.println(list);      //Output : [JAVA, JEE, JSP, SERVLETS, STRUTS]
 
        //getting an array containing all elements of the list.
 
        Object[] array = list.toArray();
 
        Arrays.sort(array);
        //Printing the elements of the returned array.
 
        for (Object obj : array)
        {
            System.out.println(obj);
        }
	}

}

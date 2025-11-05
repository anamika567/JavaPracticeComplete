package javapractice;

import java.util.ArrayList;
import java.util.Arrays;

public class ConvertArrayListToArrayAndSort {

	public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        
        list.add("JAVA");
         
        list.add("JSP");
         
        list.add("ANDROID");
         
        list.add("STRUTS");
         
        list.add("HADOOP");
         
        list.add("JSF");
         
        String[] array = new String[list.size()]; 
         
        String[] a = list.toArray(array);
         
        Arrays.sort(a);
        
        for (String string : a)
        {
            System.out.println(string);
        }
	}

}

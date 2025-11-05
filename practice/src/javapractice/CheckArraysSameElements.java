package javapractice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class CheckArraysSameElements {

	public static void main(String[] args) {

		Integer a[]= {20,45,32,21,52};
		Integer b[]= {20,32,45,52,21};
		System.out.println(isSame(a,b));
	
	}
	
	public static boolean isSame(Integer ar1[], Integer ar2[])
	{
		Set<Integer> ele1=new HashSet<Integer>(Arrays.asList(ar1));
		Set<Integer> ele2=new HashSet<Integer>(Arrays.asList(ar2));
		
		if(ele1.size()!=ele2.size())
		{
			System.out.println("length is not equal");
		}
		
		for(Integer obj:ele1)
		{
			if(!ele2.contains(obj))
			
				return false;
		}
		
		return true;
		
	}
}

package javapractice;

import java.util.Arrays;

public class RotateTheArray {

	public static void main(String[] args) {

		int a[]= {12,45,63,78,52,87};
		for(int i=0;i<a.length/2;i++)
		{
			int temp=a[i];
			a[i]=a[a.length-1-i];
			a[a.length-1-i]=temp;
			
		}
		
		System.out.println("After rotate:");
		for(int i=0;i<a.length;i++)
		{
			System.out.print(a[i]+" ");
		}
		
	}

}

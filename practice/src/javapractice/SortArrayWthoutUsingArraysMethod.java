package javapractice;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SortArrayWthoutUsingArraysMethod {

	public static void main(String[] args) {

		int a[]= {20,2,10,8,5,25,17,18,14};
		
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]>a[j])
				{
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		
		for(int i=0;i<a.length;i++)
		{
			System.out.print(a[i]+" ");
		}
	
	}

}

package javapractice;

import java.util.Arrays;

public class CheckArrayAreEqualUsingMethod {

	public static void main(String[] args) {

		String s1[]= {"java","php","python","c++","c"};
		String s2[]= {"php","python","c++","c","java"};
		String s3[]= {"java","php","python","c++","c"};
		
		System.out.println(Arrays.equals(s1, s2));
		System.out.println(Arrays.equals(s1, s3));
	}

}

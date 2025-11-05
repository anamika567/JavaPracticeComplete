package Practice;

import java.util.Arrays;

public class Test3 {

	public static void main(String[] args) {

		String s[]= {"abc","bam","sdt","opl"};
		for(int i=0;i<=s.length-1;i++)
		{
			if(s[i].contains("a"))
			{
				System.out.println(s[i]);
			}
		}
		
		
		System.out.println("sorting: ");
		
		Arrays.sort(s);
		for(int i=0;i<=s.length-1;i++)
		{
			System.out.println(s[i]);
		}
		
	}

}

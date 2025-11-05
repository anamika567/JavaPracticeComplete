package Practice;

import java.util.LinkedHashSet;

public class Test2 {

	public static void main(String[] args) {
		
		String s="proper"; 
		char ch[]=s.toCharArray();
		
		LinkedHashSet<Character> set=new LinkedHashSet<>();
		for(int i=0;i<ch.length;i++)
		{
			set.add(ch[i]);
		}
		
		for(Character c:set)
		{
			int count=0;
			for(int i=0;i<ch.length;i++)
			{
				if(c.equals(ch[i]))
				{
					count++;
				}
			}
			
			if(count==1)
			{
				System.out.print(c);
				break;
			}
		}
		
	}
	

}

package javapractice;

public class PrintVowelProgram {

	public static void main(String[] args) {
		
		String s="anamika";
		String vow="AEIOUaeiou";
		int count=0;	
		for(int i=0;i<s.length();i++)
		{ 
			if(vow.indexOf(s.charAt(i))!=-1)
			{
				count++;
				System.out.print(s.charAt(i));	
			}
			
		}
		
		System.out.println(" "+count);
	}

}

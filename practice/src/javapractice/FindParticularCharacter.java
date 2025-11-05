package javapractice;

public class FindParticularCharacter {

	public static void main(String[] args) {

		String s="anamika";
		char ch='a';
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)==ch)
			{
				count++;
			}
		}
		System.out.println("Character "+ch+ " is " +count);
		
	}

}

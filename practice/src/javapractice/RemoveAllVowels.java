package javapractice;

public class RemoveAllVowels {

	public static void main(String[] args) {

		String s="anamika";
        String str = s.replaceAll("[AEIOUaeiou]", "");
        
        System.out.println("The string without vowels...");
         
        System.out.println(str);

		
	}

}

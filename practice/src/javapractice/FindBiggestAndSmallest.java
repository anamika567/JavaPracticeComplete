package javapractice;

public class FindBiggestAndSmallest {

	public static void main(String[] args) {

		int a[]= {20,42,55,10,87,99};
		int big=a[0];
		int small=a[0];
		for(int i=1;i<a.length;i++)
		{
			if(big<a[i])
			{
				big=a[i];
			}
			else if(small>a[i])
			{
				small=a[i];
			}
		}
		System.out.println("Biggest: "+big);
		System.out.println("Smallest: "+small);
	}

}

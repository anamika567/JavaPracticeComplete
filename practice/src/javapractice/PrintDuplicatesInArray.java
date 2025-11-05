package javapractice;

public class PrintDuplicatesInArray {

	public static void main(String[] args) {

		int a[]= {12,10,12,15,28,10,15};
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]==a[j])
				{
					System.out.print(a[i]+" ");
				}
			}
		}
	}

}

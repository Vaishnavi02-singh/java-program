import java.util.Scanner;
class largedigit
{
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		int max=0;
		while(n>0)
		{
			int last=n%10;
			if(max<last)
			{
				max=last;

			}
										n=n/10;

		}
		System.out.println(max);

	}
}
			
import java.util.Scanner;
class evodcount
{
	public static void  main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		int even=0;
		int odd=0;
		while(n>0)
		{
			int last=n%10;
			if(last%2==0)
			{
				even++;
			}
			if(last%2!=0)
			{
				odd++;
			}
			n=n/10;
		}
		System.out.println("even no is"+even);
		System.out.println("odd no is"+odd);
	}
}
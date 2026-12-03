import java.util.Scanner;
class sum
{
	public static void  main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		int sum=0;
		while(n>0)
		{
			int last=n%10;
			n=n/10;
			sum=sum+last;
		}
		System.out.println(sum);
	}
}
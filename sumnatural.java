import java.util.Scanner;
class sumnatural
{
	public static int sum(int n)
	{
		if(n==0)
		{
			return 0;
		}
		return n + sum(n-1);
	}
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		int result=sum(n);
		System.out.println(result);
	}
}

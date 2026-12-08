import java.util.Scanner;
class prac1
{
	public static int fun1(int n,int m)
	{
		if(n==0 && m==0)
		{
			return 0;
		}
		
			return n+m;
		}

		
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		int m=s1.nextInt();
		int z=prac1.fun1(n,m);
		System.out.println(z);
	}
}
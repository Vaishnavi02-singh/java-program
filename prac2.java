import java.util.Scanner;
class prac2
{
	public static int fun1(int n)
	{
		
		if(n==0)
		{
			return 1;
		}
		return n*fun1(n-1);
	}
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		
		int z=prac2.fun1(n);
		System.out.println(z);
	}
}
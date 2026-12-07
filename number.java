import java.util.Scanner;
class number
{
	public static void fun1(int n, int limit)
	{
		if(n>limit)
		{
			return;
		}
		System.out.println(n);
		fun1(n+1,limit);
	}
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		fun1(1,n);
	}
}
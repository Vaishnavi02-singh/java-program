import java.util.Scanner;
class hiii
{
	public static int pow(int n, int m)
	{
		if(m==0)
		{
			return 1;
		}
		return n*pow(n,m-1);
	}
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		int m=s1.nextInt();
		int result=pow(n,m);
		System.out.println(result);
	}
}
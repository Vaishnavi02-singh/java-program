import java.util.Scanner;
class tryi
{
	public static int fact(int n)
	{
		if(n==0)
		{
			return 1;
		}
		return n*fact(n-1);
	}
public static void main(String args[])
{
Scanner s1=new Scanner(System.in);
int n=s1.nextInt();
int result=fact(n);
System.out.println(result);
}
}
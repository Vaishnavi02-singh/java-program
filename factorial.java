import java.util.Scanner;
class factorial
{
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		int fact=1;
		for(int i=1;i<=n;i++)
		{
			System.out.println(n);
			System.out.println(i);
			fact=fact*i;
			
		}
		System.out.println("factorial no is"+fact);
	}
}

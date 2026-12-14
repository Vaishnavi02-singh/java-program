import java.util.Scanner;
class armst
{
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		int rev=0;
		int temp=n;
		while(n>0)
		{
			int last=n%10;
			rev=rev*10+last;
			n=n/10;
			
		}
		if(temp==n)
		{
			System.out.println(temp);
		}
		else
		{
			System.out.println("no is not palindrom");
		}
	}
}
			
			
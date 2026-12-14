import java.util.Scanner;
class reverse1
{
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		int rev=0;
		while(n>0)
		{
			
			int last=n%10;
			rev=rev*10+last;
					n=n/10;

		}
			
		System.out.println(rev);
	}
}
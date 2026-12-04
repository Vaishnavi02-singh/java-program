import java.util.Scanner;
class palin
{
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		{
			int n=s1.nextInt();
			int temp=n;
			int rev=0;
			while(n>0)
			{
				int last=n%10;
				rev=rev*10+last;
				n=n/10;
			}
				if(temp==rev)
			{
				System.out.println("no is palindrome");
			}
			else
			{
				System.out.println("no  is not palindrome");
			}
			
			
		}
	}
}
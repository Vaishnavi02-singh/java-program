import java.util.Scanner;
class palin
{
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		{
			int n=s1.nextInt();
			int rev=0;
			while(n>0)
			{
				int last=n%10;
				rev=rev*10+last;
				if(n==rev)
			{
					System.out.println("rev no is"+rev);
			}
			
				n=n/10;
			}
			
		}
	}
}
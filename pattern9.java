import java.util.Scanner;
class pattern9
{
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		for(int i=1;i<=n;i++)
		{
			//space
			for(int s=1;s<=i-1;s++)
			{
				System.out.print(" ");
			}
			//pattern
			for(int j=1;j<=n*2-1;j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
}}
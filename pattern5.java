import java.util.Scanner;
class pattern5
{
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		int m=s1.nextInt();
		for(int i=1;i<=n;i++)
		{
			for(int s=1;s<=(n-i);s++);
			{
			System.out.print(" ");
			}
			for(int j=1;j<=m;j++)
			{
				System.out.print("*");
			}
			System.out.println();
			
		}
}}

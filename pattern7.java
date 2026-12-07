import java.util.Scanner;
class pattern7
{
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		int m=s1.nextInt();
		for(int i=1;i<=n;i++)
		{
			for(int s=1;s<=i-1;s++)
			{
				System.out.print(" ");
			}
			for(int j=5;j<=i;j++)
			{
			System.out.print("*");
			}
			System.out.println();
		}
	}
}
import java.util.Scanner;
class pattern8
{
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		for(int i=1;i<=n;i++)
		{
		//space
		for(int s=1;s<=n-i;s++)
		{
			System.out.print(" ");
		}
		//pattern
		for(int j=1;j<=2*i-1;j++)
		{
			System.out.print("*");
		}
		//line break
		System.out.println();
		}
	}
}
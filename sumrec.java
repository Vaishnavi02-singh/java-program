import java.util.Scanner;
class sumrec
{
	public static void printnum(int n)
	{
		if(n==0)
		{
			return ;
		}
						System.out.println(n);

										printnum(n-1);

	}
	
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		printnum(n);



		
	}
}
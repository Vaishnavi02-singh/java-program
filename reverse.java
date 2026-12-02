import java.util.Scanner;
class reverse
{
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		for(int i=1;i<=n;i++)
		{
			 int last=n%10;
			 					System.out.print(last);


		}
					n=n/10;


}
}

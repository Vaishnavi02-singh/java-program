import java.util.Scanner;
class pow
{

	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		int m=s1.nextInt();
		int res=1;
		for(int i=1;i<=m;i++)
		{
			res=res*n;
		}
		System.out.println(res);
	}
}

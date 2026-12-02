import java.util.Scanner;
class nummultiply
{
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		int multi=1;
		if(n==0)
		{
			System.out.println("multi is zero");
			return;
		}
		while(n>0)
		{
			int last=n%10;
			n=n/10;
			multi=multi*last;
			if(last==0)
			{
				System.out.println("number zero nhi hona chahiye");
				return;
			}
		}
				System.out.println(multi);
	}
}

		
		
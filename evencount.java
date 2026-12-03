import java.util.Scanner;
class evencount
{
	public static void  main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		int count=0;
		while(n>0)
		{
			int last=n%10;
			if(last%2==0)
			{
				count++;
			}
							n=n/10;
			
			

		}
		System.out.println("even no is"+count);

	}
}
import java.util.Scanner;
class oddpro
{
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		{
			int n=s1.nextInt();
			int pro=1;
			while(n>0)
			{
				int last=n%10;
				if(last%2!=0)
				{
					pro=pro*last;
				}
				n=n/10;
			}
			System.out.println(pro);
		}
	}
}

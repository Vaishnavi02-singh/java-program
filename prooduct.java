import java.util.Scanner;
class prooduct
{
	public static int pro(int n,int limit)
	{
		if(limit == 0)
		{
			return 1;
		}
		return limit*pro(n,limit-1);
	}
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		int result=pro(n,n);
		System.out.println(result);
	}
}
	
		
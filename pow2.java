import java.util.Scanner;
class pow2
{
	public static int fun1(int x, int y)
	{
		if(y==0)
		{
			return 1;
		}
		
		return x*fun1(x,y-1);
	}
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int x=s1.nextInt();
		int y=s1.nextInt();
		int ans=fun1(x,y);
		System.out.println(ans);
		
		
		s1.close();
		
	}
}
		
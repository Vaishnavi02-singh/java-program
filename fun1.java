import java.util.Scanner;
class ev
{
	public static void evn(int n)
	{
		if(n%2==0)
		{
			System.out.println("no is even");
		}
		else{
			System.out.println("no is odd");
		}
	}
}
class fun1
{

	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
		ev.evn(n);
	}
}
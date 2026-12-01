import java.util.Scanner;
class swap2
{
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		System.out.println("enter first no");
		int x=s1.nextInt();
		System.out.println("enter second no");
		int y=s1.nextInt();
		x=x+y;
		y=x-y;
		x=x-y;
		System.out.println(x);
		System.out.println(y);
	}
}
	
import java.util.Scanner;
class swap1
{
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int x=s1.nextInt();
		int y=s1.nextInt();
		int z;
			System.out.println("enter first value"+x);
			System.out.println("enter second value"+y);
		z=x;
		x=y;
		y=z;
		System.out.println(x);
		System.out.println(y);
	}
}
		
			
	
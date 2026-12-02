import java.util.Scanner;
class guess
{
	public static void main(String args[])
	{
		System.out.println("enter any no ");
		Scanner s=new Scanner(System.in);
		int a=239;

		while(true)
		{
										int x=s.nextInt();

if(a==x)
{
	System.out.println("entered no is right");
	break;
}
else if(a>x)
{
	System.out.println("entered no is smaller");
}
else{
	System.out.println("entered no is greater");
}
		}
		s.close();
}
}
		
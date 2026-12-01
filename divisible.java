import java.util.Scanner;
class divisible
{
	public static void main(String args[])
	{
		Scanner s=new Scanner(System.in);
		while(true)
		{
					int x=s.nextInt();

		if(x%10 == 5 || x%10 == 0)
		{
			System.out.println("yes divisible by five");
			break;
		}
		else
		{
			System.out.println("no not divisible by five");
		}
		}
	}
}
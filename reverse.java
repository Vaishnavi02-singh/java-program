import java.util.Scanner;
class reverse
{
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		int n=s1.nextInt();
			while(n>0)
			{
				int last=n%10;
				int start=last;
				n=n/10;
				System.out.print(start);
			}
			

}
}

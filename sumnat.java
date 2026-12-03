import java.util.Scanner;
class sumnat
{
	public static void main(String args[])
	{
	Scanner s1=new Scanner(System.in);
	int n=s1.nextInt();
	int count=0;
	while(n>0)
	{
				count++;
				n=n/10;
				
	}
	System.out.println("total digit"+count);															`	`	
	
	}
}
		
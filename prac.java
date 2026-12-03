import java.util.Scanner;
class prac
{
	public static void main(String args[])
	{
	Scanner s=new Scanner(System.in);
int x=s.nextInt();
System.out.println(x);
if(x>0)
{
	System.out.println("entered no is positive");
}
else if(x<0)
{
	System.out.println("entered no is negative");
}
else{
	System.out.println("entered no is zero");
	}
		s.close();

	}
}


import java.util.Scanner;
class largest
{
public static void main(String args[])
{
	Scanner s1=new Scanner(System.in);
	System.out.println("enter any three no");
	int a=s1.nextInt();
	int b=s1.nextInt();
	int c=s1.nextInt();
	if(a>b && a>c)
	{
		System.out.println("a is greater");
	}
	else if(b>c && b>a)
	{
		System.out.println("b is greater");
	}
	else{
		System.out.println("c is greater");
	}
	
}
}

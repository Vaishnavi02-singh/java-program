import java.util.Scanner;
class swap3
{
public static void main(String args[])
{
	Scanner s1=new Scanner(System.in);
	System.out.println("enter first no");
	int a=s1.nextInt();
	System.out.println("enter second no");
	int b=s1.nextInt();
	a=a*b;
	b=a/b;
	a=a/b;
	System.out.println(a);
	System.out.println(b);
}
}
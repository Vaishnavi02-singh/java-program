import java.util.Scanner;
class proodd
{
public static void main(String args[])
{
	Scanner s1=new Scanner(System.in);
	long n=s1.nextInt();
	long pro=1;
	for(int i=1;i<=n;i++)
	{
		if(i%2!=0)
		{
			pro=pro*i;
		}
}
		System.out.println(pro);

}
}

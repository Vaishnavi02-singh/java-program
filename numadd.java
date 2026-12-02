import java.util.Scanner;
class numadd
{
public static void main(String args[])
{
Scanner s1=new Scanner(System.in);
System.out.println("enter no for addition");
int n=s1.nextInt();
if(n==0)
{
	System.out.println("addition is zero");
}

int sum = 0;
while(n>0)
{
	int last=n%10; //last digit find krega
	n=n/10; //last digit remove krega
	sum=sum+last;
}
System.out.println(sum);

}
}
	
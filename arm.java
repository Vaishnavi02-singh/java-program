import java.util.Scanner;
class arm
{
    public static void main(String args[])
    {
        Scanner s1 = new Scanner(System.in);
        System.out.println("Enter number:");
        int n = s1.nextInt();
		int temp=n;
		int sum=0;
		while(n>0)
		{
			int last=n%10;
			sum=sum+(last*last*last);
			n=n/10;
		}
		if(sum==temp)
		{
			System.out.println("no is armstrong");
		}
		else
		{
			System.out.println("no is not armstrong");
		}
		
    }
}

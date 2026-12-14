import java.util.Scanner;
class arr
{
	public static void main(String args[])
	{
		Scanner s1=new Scanner(System.in);
		System.out.println("enter any 5 no");
		int arr[]=new int[5];
		int sum=0;
		int pro=1;
		int max=0;
		int min=0;
		
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=s1.nextInt();
			sum=sum+arr[i];
			pro=pro*arr[i];
			max=arr[i];
			min=arr[i];

		}
		for(int i=0;i<arr.length;i++)
		{
					System.out.println("inter number is = "+arr[i]);
					if(arr[i]>max)
			{
				max=arr[i];
			}
			if(arr[i]<min)
			{
				min=arr[i];
			}
			
		}
					System.out.println("sum is = "+sum);
					System.out.println("product is = "+pro);
					System.out.println(max);
					System.out.pritnln(min);
					


	}
}


import java.util.Scanner;

class arm
{
    public static void main(String args[])
    {
        Scanner s1 = new Scanner(System.in);

        System.out.println("Enter number:");
        int n = s1.nextInt();

        int count = 0;

        while(n > 0)
        {
            n = n / 10;
            count++;
        }

        System.out.println("Total digits = " + count);
    }
}

import java.util.Scanner;

class cpl
{
    public static void main(String args[])
    {
        int j, p = 0;
        double per;

        Scanner s = new Scanner(System.in);
        int i[] = new int[5];

        System.out.println("Enter marks of 5 subjects:");

        for (j = 0; j < 4; j++)
        {
            i[j] = s.nextInt();
            p = p + i[j];
        }

        per = (p / 500.0) * 100;  // correct percentage calculation

        System.out.println("Total Marks = " + p);
        System.out.println("Percentage  = "+ per+ ".2f%");
if(i[j]<=35)
{
System.out.println("you are fail");
}
else
{
System.out.println("you are passed");
}
    }
}

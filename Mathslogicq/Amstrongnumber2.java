import java.util.*;
class Amstrongnumber2
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int c = 0, temp = n;
        while(n>0)
        {
            c++;
            n = n / 10;
        }
        int sum = 0;
        n = temp;
        while(n>0)
        {
            int rem = n % 10;
            sum += (int) Math.pow(rem, c);
            n = n / 10;
        }
        if(sum==temp)
        {
            System.out.println("Amstrongnumber");
        }
        else
        {
            System.out.println("Not Amstrong number");
        }

    }
}
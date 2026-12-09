import java.util.*;
public class Palindrome {
    static boolean palindrome(String name)
    {
        int start = 0;
        int end = name.length()-1;
        while(end>start)
        {
            if(name.charAt(start)!=name.charAt(end))
            {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
    public static void main(String args[])
    {
        String name = "sabas";
        if(palindrome(name))
        {
            System.out.println("Palindrome");
        }
        else
        {
            System.out.println("Not a palindrome");
        }
    }
}

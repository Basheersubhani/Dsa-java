import java.util.*;
public class Vowelsconsonants {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int vowels = 0;
        int consonants = 0;
        s = s.toLowerCase();
        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == '0' || ch == 'u') {
                vowels++;
            } else {
                consonants++;
            }
        }
        System.out.println(vowels);
        System.out.println(consonants);
    }
}

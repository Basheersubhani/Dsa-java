public class Countloweruppercase {
    static int[] count(String str)
    {
        int lower = 0;
        int upper = 0;
        for(int i=0;i<str.length();i++)
        {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                lower++;
            }
            if (ch >= 'A' && ch <= 'Z') {
                upper++;
            }
        }
        return new int[]{lower,upper};
    }
    public static void main(String[] args) {
        String str = "BasheerGSK";
        int[] result = count(str);
        System.err.println(result[0]);
        System.err.println(result[1]);
    }
}

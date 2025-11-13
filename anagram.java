import java.util.Scanner;

public class anagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.next();
        String s2 = sc.next();

        int dp[] = new int[26];

        if(s1.length()==s2.length())
        {
            for(int i=0;i<s1.length();i++)
            {
                dp[s1.charAt(i)-'a']++;
                dp[s2.charAt(i)-'a']--;
            }

            boolean b = false;

        for(int j=0;j<26;j++)
        {
            if(dp[j]==0)
            {
                b = true;
            }
            else{
                b = false;
                break;
            }
        }
        if(b)
            System.out.println("Anagram");
            else
              System.out.println("Not Anagram");

        }
        else
        {
            System.out.println("Not Anagram");
        }
    }
}

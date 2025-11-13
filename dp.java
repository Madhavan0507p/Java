import java.util.Scanner;

public class dp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int dp[] = new int[26];
        s.toLowerCase();
        for(int i=0;i<s.length();i++)
        {
            dp[s.charAt(i)-'a']++;
        }
        for(int j=0;j<26;j++)
        {
            if(dp[j]>0)
            {
                System.out.println((char)(j+97)+" -> "+dp[j]);
            }
        }
    }
}

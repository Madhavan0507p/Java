
import java.util.Scanner;

public class isogram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 =sc.nextLine();

        int dp[] = new int[26];
        s1.toLowerCase();
        for(int i=0;i<s1.length();i++)
        {
            dp[s1.charAt(i)-'a']++;
        }
        boolean b = false;
        for(int j=0;j<26;j++)
        {
            if(dp[j]>1)
            {
                System.out.println("Not Isogram");
                b = false;
                return;
            }
            else{
                if(dp[j]==1)
                {
                    
                    b = true;
                }
            }
        }
        if(b)
            System.out.print("Isogram");
        else
            System.out.print("Not Isogram");
    }
}
 
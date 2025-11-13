import java.util.Scanner;
public class st {
    public static void main(String args[])
    {
        Scanner s = new Scanner(System.in);
        String str = s.nextLine();
        int count;
        char c[] = str.toCharArray();
        for(int i=0;i<str.length();i++)
        {
            count =1;
            if(c[i]!='1')
            {
                for(int j=i+1;j<str.length();j++)
                {
                    if(c[i]==c[j])
                    {
                        count++;
                        c[j] = '1';
                    }
                }
                System.out.println(str.charAt(i)+" -> "+count);
            }

        }
    }
}

import java.util.Scanner;
public class fact {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int m=0;
        if(num>0)
        {
            m = fact(num);
        }
        System.out.println(m);
    }

    static int fact(int num)
    {
        if(num == 0 || num==1)
            return 1;
        else
            return num*fact(num-1);
    }
}

import java.util.*;
public class add {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int nn = sum(n);
        System.out.print(nn);
    }
    static int sum(int n)
    {
        int s=0;
        while(n>0)
        {
            int r = n%10;
            s += r;
            n /=10;
        }
        if(s>9)
        {
            return sum(s);
        }
        else   
            return s;
    }
}

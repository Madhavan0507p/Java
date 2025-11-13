import java.util.*;
public class fibo {
    public static void main(String ar[])
    {
        Scanner s = new Scanner(System.in);
        int a1 = 0;
        int a2 =1;
        int a3;
        int n = s.nextInt();
        for(int i=0;i<n;i++){
            System.out.print(a1+" ");
        a3 = a1+a2;
        a1=a2;
        a2=a3;
        }
    }
}

import java.util.Scanner;

public class number {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int temp = num;
        int max1 =0,max2=0;
        while(num!=0)
        {
            int r = num%10;
            
            max1 = Math.max(max1,r);
            num /=10;
        }

        while(temp!=0)
        {
            int re = temp%10;
            if(re%2==1 && re!=max1)
            {
                max2 = Math.max(max2,re);
            }
        }


        System.out.print(max1+""+max2);
    }
}

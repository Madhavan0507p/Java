import java.util.Scanner;
public class strong {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number :");
        int num = sc.nextInt();
        int temp = num;
        int sum = 0;

        while(num>0)
        {
            int r = num %10;
            sum += fact(r);
           // System.out.println(sum);
            num /= 10;
        }
        System.out.println(sum == temp?"yes":"No");
    }
    static int fact(int num)
    {
        if(num == 0 || num==1)
            return 1;
        else
            return num*fact(num-1);
    }
}

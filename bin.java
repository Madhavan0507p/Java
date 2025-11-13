import java.util.Scanner;

class Int2Bin{
    public static void main(String aras[])
    {
        Scanner s = new Scanner(System.in);
        int t = s.nextInt();
        String str = Integer.toBinaryString(t);
        System.out.println(str);
        
    }
}
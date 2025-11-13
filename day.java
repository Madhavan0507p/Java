import java.util.*;
class Day
{
    /*public static void main(String args[])
    {
        Scanner s  = new  Scanner(System.in);
        int i =1;
        int j =6;
        while(i++<--j)
        {
            System.out.print(i*j+" ");
            //  output    10,12
        }
    }
*/
public static void main(String[] args) {
    Scanner s  = new  Scanner(System.in);
    int n = 1234;
    int a=0,m=0;
    while(n>0)
    {
        int  r = n%100;
        a = (a*100)+r;
        n=n/100;
        
    }
    //System.out.println(a);
    while (a>0) {
        int r = a%10;
        m = (m*10) +(r);
        a/=10;
    }
    System.out.println(m);
    
}
}
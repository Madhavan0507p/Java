import java.util.*;
public class pattern {

    // increasing  pattern

    /*public static void main(String ar[])//increment pattern
    {
    int r =5;
    //int c =4;
    for(int i=0;i<r;i++)
    {
        for(int j=0;j<=i;j++)
        {
            System.out.print("* ");
        }
        System.out.println();
    }

}*/


// decereasing pattern


/*public static void main(String ar[])
    {
    int r =5;
    //int c =4;
    for(int i=r-1;i>=0;i--)
    {
        for(int j=0;j<=i;j++)
        {
            System.out.print("* ");
        }
        System.out.println();
    }

}
    */

    // halo pattern

    /*public static void main(String ar[])
    {
    int n =7;
    
    for(int i=0;i<n;i++)
    {
        for(int j=0;j<n;j++)
        {   
            if(i==0 || j==0 || i== (n-1)|| j==(n-1))
                System.out.print("* ");
            else 
                System.out.print("  ");
        }
       
        System.out.println();
    }

}*/

//cross symbol or X



/* public static void main(String ar[])
    {
    int n =5,mid;
    if(n%2!=0)
    {
        mid = n/2;
    for(int i=0;i<n;i++)
    {
        for(int j=0;j<n;j++)
        {
            if(i==j || i+j == (n-1) || i==mid || j==mid)
                System.out.print("*");
            else
                System.out.print(" ");
        }
        System.out.println();
    }
}
*/

//star pattern

/*public static void main(String ar[])
    {
    int n=5;
    for(int i=0;i<n;i++)
    {
        for(int j=0;j<n;j++)
        {
            if(i==0 || j==(n-1) || i+j == (n-1))
             System.out.print("* ");
            else
                System.out.print(" ");
        }
        System.out.println();
    }
        */



        //in x alphabet pattern 



       /*public static void main(String ar[])
        {
        int n =5;
        char ch = 'A';

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(i==j || i+j == (n-1))
                {
                    System.out.print(ch);
                }
                else
                    System.out.print(" ");
            }
            System.out.println();
            ch++;
        }
    }
    */
        /*public static void main(String ar[])
        {
        int n =5;
        char ch = 'A';
        int mid=n/5;

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(i==0 || j==0 || i== (n-1)|| j==(n-1))
                {
                    System.out.print(ch+" ");
                }
                else
                    System.out.print("  ");
            }
            System.out.println();
                ch++;
        }
    }
    */

    //pyramid pattern

    public static void main(String ar[])
    {
         int n = 5;
         int star = 1;
         for(int i=0;i<n;i++)//row
         {
            int space = n-i-1;
            for(int j=0;j<space;j++)//space
            {
                System.out.print("  ");
            }
            for(int k=0;k<star;k++)//star
            {
                System.out.print("* ");
            }
            star +=2;
            System.out.println();
         }


         for(int i=(n-1);i>=0;i--)//row
         {
            int space = n-i-1;
            for(int j=0;j<space;j++)//space
            {
                System.out.print("  ");
            }
            for(int k=0;k<star;k++)//star
            {
                System.out.print("* ");
            }
            star = (i*2) + 1;
            System.out.println();

         }
    }
}


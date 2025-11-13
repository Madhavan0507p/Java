import java.util.*;
public class day7 {
    public static void main(String args[])
    {
        vending();
    }


    public static void frequency()
    {
        int arr[] = new int[]{3,8,4,2,3,4,8};
        
        for(int i=0;i<arr.length;i++)
        {
            int c =1;
            for(int j=i+1;j<arr.length;j++)
            {
            if(arr[i] == arr[j] && arr[j]!=-1)
            {
                c++;
                arr[j]=-1;
            }
            }
            if(arr[i]!=-1)
                System.out.println(arr[i]+"-"+c);
        }
    }



    public static void frequ()
    {
        int arr[] = new int[]{1,2,3,1,2,1,1};
        int n =arr.length;
        
        int freq[] = new int[100];

        for(int i=0;i<n;i++)
        {
            freq[arr[i]]++;
        }

        for(int i=0;i<n;i++)
        {
            if(freq[i]!=0)
            System.out.println(arr[i]+" : "+freq[arr[i]]);
        }
        
    } 

    public static void leader()
    {
        int arr[] = new int[]{10,12,8,6,4,5};
        int n = arr.length;
        for(int i=0;i<n;i++)
        {
            int lead =0;
            for(int j=i+1;j<n;j++)
            {
                if(arr[i]>arr[j])
                    lead = arr[i];
                else
                    break;
            }
            if(lead!=0)
            System.out.print(lead+" ");
        }
        System.out.print(arr[n-1]);
    }
    

    public static void lead()
    {
        int arr[] = new int[]{10,12,8,6,4,5};
        int n = arr.length;
        int max = arr[n-1];
        for(int i=n-1;i>=0;i--)
        {
        if(arr[i]>max)
        {
            System.out.print(arr[i]+" ");
            max =arr[i];
        }
    }
    }

    /*public static void left()
    {
        int arr[] = new int[]{10,6,5,12,13};
        int n = arr.length;
        for()
        {
            for()
            {
            int temp = arr[i];
            }
        }
    }

*/

    public static void vending()
    {
        Scanner sc = new Scanner(System.in);
        int n  = 3;//sc.nextInt();//no of bottle
        int k = 10;//sc.nextInt();//temperature of the machine
        int d = 3;//sc.nextInt();//distance b/w machine and man
        int lower = 8;//sc.nextInt();
        int upper = 10; //sc.nextInt();//range
        //n lines of will be input  provided && each line consists of two values
        //1.temperature of the coc bottle
        //2.price of the bottle

        int finalp = Integer.MAX_VALUE;
        for(int i=0;i<n;i++)
        {
                int deg = sc.nextInt();
                int price = sc.nextInt();
                deg = (deg<k)?(deg+d):(deg-d);
                deg = (deg>k)?k:deg;

                if(deg>=lower && deg<=lower)
                {
                    finalp = Math.min(finalp,price);

                }
                finalp = (finalp==Integer.MAX_VALUE)?-1:finalp;
                System.out.println(finalp);
            }
    }


                                            //STRING
//Strings are immutable in java
different ways to create a string

String str = "Hello";//1.literal assignment   ===  heap memory to SEP
String str = new String("hello")//2.new key word ===  directly SEP   //SEP  DOES NOT ALLOW DUPLICATE VALUES
//unreferede objects #garbage collector removes the un refered object values




 }

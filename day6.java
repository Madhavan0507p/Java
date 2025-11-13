import java.util.*;
public class day6 {

    public static void main(String args[])
    {
        arrange();
    }




    //nutriialize the numbers


   /*  public static void nutre()
    {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int maximum = Math.max(Math.max(a,b),c);
        int count = 0;
        while(!(a==b && b==c && a==c))
        {
            int maxi = Math.max(Math.max(a,b),c);
            int mini = Math.min(Math.min(a,b),c);
            int middle = a+b+c-mini-maxi;
            a = maxi-1;//7,6,5,6
            b = mini+1;//3,4,5,6
            c = middle+1;//5,6,7,6
            if(a>maximum || b>maximum || c>maxinum)
            {
                count =-1;
                break;
            }
            count++;

        }

        System.out.println(a+" "+b+" "+c);
        System.out.print(count);
    }
        */



    //array print the index of the number


    public static void Arrayadd()
    {
        Scanner sc = new Scanner(System.in);
        int n = 7;
        int count =0;
        int arr[] = new int[]{1,3,6,4,7,3,2};
        int tar = 3;
        for(int j=0;j<n;j++)
        {
            if(tar == arr[j])
            {
                System.out.println("index position: "+j);
                count++;
            }
        }
        System.out.println("count: "+count);

    }
    
    
    public static void Repeated()
    {
        int n =7;
        int arr[] = new int[]{1,2,3,3,6,5,2};
        
        for(int i=0;i<n;i++)
        {
            int count=1;

            for(int j=i+1;j<n;j++)
            {
                if(arr[i] == arr[j])
                {
                    count++;
                }
            
            }
            if(count>1)
                System.out.println(arr[i]);
            
        }


    }



    public static void Nonrepeated()
    {
        int n =7;
        int arr[] = new int[]{1,2,3,3,6,5,2};
        
        for(int i=0;i<n;i++)
        {
            int count=1;

            for(int j=i+1;j<n;j++)
            {
                if(arr[i]!=-1 && arr[j]==arr[i])
                {
                    count++;
                    arr[j]=-1;
                }
            
            }
            if(count==1 && arr[i]!=-1)
                System.out.print(arr[i]+" ");
            
        }


    }



    public static void Both()
    {
        int n =7;
        int arr[] = new int[]{1,2,3,3,6,5,2};
        
        for(int i=0;i<n;i++)
        {
            int count=1;

            for(int j=i+1;j<n;j++)
            {
                if(arr[i]!=-1 && arr[j]==arr[i])
                {
                    count++;
                    arr[j]=-1;
                }
            
            }
            if(count==1 && arr[i]!=-1)
                System.out.print(arr[i]+" ");
        }
        for(int ele :arr)
        {
            if(ele !=-1)
            {
                System.out.print(ele+" ");
            }
        }
         


    }


    public static void arrange()
    {
        int n = 4;
        int count =0;
        int arr[] = new int[]{0,0,1,1,0,1};
        for(int i=0;i<n;i++)
        {
            if(arr[i]==1)
            {
                count++;
            }
        }
        for(int j=0;j<=count;j++)
        {
            arr[j] = 1;
        }
        for(int k=count+1;k<n-count;k++)
        {
            arr[k] = 0;
        }
        for(int m=0;m<n;m++)
        {
            System.out.print(arr[m]+" ");
        }
    }
}

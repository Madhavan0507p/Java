import java.util.*;
class array 
{
    public static void main(String ar[])
    {
        Scanner s=new Scanner(System.in);
        int n=7;
        int a[]=new int[]{1,1,5,3,1,3,5};
        int b[]=new int[]{10,20,30,15,17,19,7};
        int res[]=new int[n];

        for(int i=0;i<n;i++)
        {
            int count=0,sum=0;
            for(int j=0;j<n;j++)
            {
                if(a[i]==a[j])
                {
                    count++;
                    sum += b[j];
                }
            }
            int average=(int)(sum/count);
            res[i]=b[i]-average;
        }

        for(int i=0;i<n;i++)
        System.out.print(res[i]+" ");
    }
}


// import java.util.*;
// class Main {
//     public static void main(String[] args) {
//         Scanner s= new Scanner(System.in);
//         int n=s.nextInt();
//         int a[]= new int[n];
//         int b[]= new int[n];
//         int res[]= new int[n];
//         for (int i=0;i<n;a[i++]=s.nextInt());
//         for (int i=0;i<n;b[i++]=s.nextInt());
        
//         Map<Integer,int[]>map=new HashMap<>();
//         for (int i=0;i<n;i++) {
//             map.putIfAbsent(a[i],new int[2]); 
//             map.get(a[i])[0 
]+=b[i];
//             map.get(a[i])[1]++;
//         }
//         for (int i=0;i<n;i++) {
//             int[] val=map.get(a[i]);
//             int avg =val[0]/val[1];
//             res[i]=b[i]-avg;
//         }
//         for (int i=0;i<n;i++)
//             System.out.print(res[i]+ " ");
//     }
// }
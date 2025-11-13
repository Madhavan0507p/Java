// import java.util.*;
// public class day5 
// {
//     public static void main(String args[])
//     {
//         Scanner sc = new Scanner(System.in);
//         int[] num = new int[]{2,1,3,1};
//         int count=0;
//         for(int i=0;i<num.length;i = i+num[i])
//         {
//                 count++;
//         }
//         System.out.println(count);
//     }
    
// }

import java.util.*;
class day5
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[]{70,23,13,26,72,19};
        int left =0,right=1,count=0;
        while(left<arr.length && right<arr.length)
        {
            if(arr[left]%2==1 && arr[right]%2==0)
            {
                 count++;
            }
            left++;
            right++;
               
        }
        System.out.println(count);
    }
}
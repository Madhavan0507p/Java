// import java.util.Scanner;

// public class day2 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String st = sc.nextLine();
       
//         String num[] = st.split(",");
//         int a[] = new int[num.length];
//         for(int i=0;i<num.length;i++)
//         {
//             int n = Integer.parseInt(num[i]);
//                 a[i] = n;;
//         }
//         int even=0;
//         int odd =0;
//         for(int i=0;i<a.length;i++)
//         {
//             if(a[i]%2==0)
//             {
//                 even++;
//             }
//             else
//             {
//                 odd++;
//             }
//         }

// System.out.print(Math.min(even, odd));
//     }
    
// }



// import java.util.*;
// class day2{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int A[] = new int[n];
//         int B[] = new int[n];
//         for(int i=0;i<n;i++) A[i] = sc.nextInt();
//         for(int j=0;j<n;j++) B[j] = sc.nextInt();

//         Arrays.sort(A);
//         Arrays.sort(B);
         
//         int i=0,j=n-1;
//         while(i<j)
//         {
//             int a = B[i];
//             B[j] = B[i];
//             B[i] = B[j];
//             i++;
//             j--;

//         }
//         int sum =0;

//         for(int k=0;k<n;k++)
//         {
//             sum += A[i]*B[i];
//         }
//         System.out.print(sum);

//     }
// }
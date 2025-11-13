// import java.util.*;
// public class day4 {
//     public static void main(String args[])
//     {
//         Scanner sc = new Scanner(System.in);
//         String str = sc.next();
//         while(str.length()>0)
//         {

//             if(str.length()==2) break;
//             else str = hdfs(str);
//         }
//     }   

//         public static String hdfs(String str)
//         {
//             int left = 0,right =1;
//             while(left < str.length() && right<str.length())
//             {
//                 char ch = str.charAt(left);
//                 char ch2 = str.charAt(right);
//                 if(ch == ch2)
//                 {
//                     str = str.replace(ch,' ');
//                     str = str.replace(ch2,' ');
//                     str = str.replaceAll("\\s+","");
//                     return str;
//                 }
//                 left++;
//                 right++;
//             }
//     }
// }


// import java.util.*;
// class day4
// {
//     public static void main(String args[])
//     {
//         Scanner sc = new Scanner(System.in);
//         String ar = sc.next();
//         Stack<Character> st = new Stack<>();
//         st.push(ar.charAt(0));
//         for(int i=1;i<ar.length();i++)
//         {
//             char ch = ar.charAt(i);
                
//                 if( st.size()>0&&st.peek() == ch)
//                 {
//                     st.pop();
//                 }
//                 else{
//                     st.push(ch);
//                 }
            
//         }
//         for(char c : st)
//         {
//             System.out.print(c);
//         }
//     }
// }


import java.util.*;
class day4
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.next();
        String s2 = sc.next();
        int c =0;
        while(!s1.equals(s2))
        {
            if(c<=s1.length())
            {
                s1 = rotate(s1);
                c++;
            }
            else
            {
                System.out.println("NO");
                return;
            }  
        }
        System.out.println("YES");        
        
    }
    public static String rotate(String ss)
    {
        char ar[] =ss.toCharArray();
        char temp = ar[0];
        int left=0;
        int right=1;
        while(left<ss.length() &&  right<ss.length())
        {

             ar[left] = ar[right];
             left++;
             right++;
        }
        ar[ar.length-1] = temp;
        String str = Arrays.toString(ar);
        System.out.println(str);
        return str;
    }
}
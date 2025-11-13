import java.util.*;
public class day8 {
    public static void main(String args[])
    {
        //String s1 = "hello";
        //System.out.println(s1.endsWith(s1));
        //System.out.println(s1.startsWith(s1));
        //String s2 = "Maintain the class notes properly";
        //System.out.println(s2.contains("class"));



        /*String ss1 = "!@#$%^&*()";
        String ss2 = "      ";
        String ss3 = "";
        System.out.println(ss1.isEmpty());
        System.out.println(ss2.isEmpty());
        System.out.println(ss2.isBlank());
        System.out.println(ss3.isEmpty());
        */


        /*String sss1 = "hello all !!";
        System.out.println(sss1.replace("h","H"));
        System.out.println(sss1);
        System.out.println(sss1.replace("hello","Hey"));
        System.out.println(sss1);*/

         
        String str1 ="     hi guys !   ";
        System.out.println(str1.trim());


        String s = "a12b2c3";
        int n = s.length();
        for(int i=0;i<n-1;i++)
        {
            char ch = s.charAt(i);
            char temp = s.charAt(i+1);
            int x=0;
            while(!(temp>=97 && temp<=122))
            {
                x = (x*10) + (temp-48);
                i++;
                temp = s.charAt(i+1);
            }
        }
    }
}

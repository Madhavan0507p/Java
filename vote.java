import java.util.Scanner;
public class vote {

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age : ");
        int age = sc.nextInt();
        if(age >= 18)
        {
            System.out.println("You are eligible to vote");
        }
        else if(age<18)
        {
            System.out.println("You are not elilgible to vote");
        }
        else
            System.out.println("Enter a valid age");
    }
}
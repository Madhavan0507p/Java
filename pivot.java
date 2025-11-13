public class pivot {
    public static void main(String args[])
    {
        int  n = 6;
        int j =n+1;
        int sum=0,target=0;
        for(int i=1;i<n;i++)
        {
            sum=sum+1;
            System.out.print(i+" ");
        }
        while(sum!=target)
        {  
             target = target+j; 
             System.out.println(" "+j);
            j++;

        }

       
    }
    
}

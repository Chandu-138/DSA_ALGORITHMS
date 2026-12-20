public class pattern4 
{
    public static void main(String args[])
    {
        int num =1;
        int n =6;
        for(int i=0; i<n; i++)
        {
            for(int j=1; j<i; j++)
            {
            
                System.out.print(num);
                num=num+1;
            }
            System.out.println(" ");
        }
    }    
}

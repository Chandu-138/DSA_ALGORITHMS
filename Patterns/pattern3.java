public class pattern3 
{
    public static void main(String args[])
    {
        int n =5;
        for(int i=0; i<n; i++)
        {

            // numbers
            //space
            //numbers

            for(int j=1 ; j<=i; j++)
            {
                System.out.print(j);

            }
                for(int k=0 ; k<2*(n-i-1); k++) //spaces 6  4 2 0
                {
                    System.out.print(" ");
                }

                 for(int j=i ; j>0; j--) //opp fashion
            {
                System.out.print(j);

                
            }
            System.out.println("");
        }
    }    
}

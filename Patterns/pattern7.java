public class pattern7 
{
    public static void main(String args[])
    {
        int n=5;
        for(int i=0; i<5; i++)
        {
            for(int j=0 ; j<n-i-1; j++)

                {
                    System.out.print(" ");
                }
                
                // characters

                char ch='A';
                int breakk= (2*i+1) /2;
                for(int k=0 ; k<2*i +1; k++)
                {
                    System.out.print(ch);
                    if (k< breakk)
                        ch++;
                    else
                        ch--;
                    }

                 for(int j=0 ; j<n-i-1; j++)

                {
                    System.out.print(" ");
                }
        
                System.out.println(" ");
        
        
            }
    }    
}

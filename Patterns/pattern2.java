public class pattern2 
{
    public static void main(String args[])
    {
        int n=8;
        for (int i=0 ; i<n ; i++)
        {

            int start =1;
            if(i%2 == 0)
                start=1;
            else

                start =0;

            for(int j=1 ; j<i ; j++)
            {
                System.out.print(start);
                start=1-start;  //fliping o and 1

            }

            System.out.println(" ");
        }
        System.out.println(" ");
    }    
}

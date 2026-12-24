
import java.util.Scanner;

class Solution 
{
    public int numOfSubarrays(int[] arr, int k, int threshold) 
    {
        int c=0,a;

        for(int i=0;i<=arr.length-k;i++)
        {
            a=0;
            int s=0;

            while(a<k)
            {
                s+=arr[i+a];
                a++;
            }

            if(s>=k*threshold)
                c++;
        }

        return c;
    }

    public static void main(String[] args)
    {
        int n;
        Scanner in = new Scanner(System.in);

        System.out.println("Enter the value of n");
        n=in.nextInt();

        int arr[]=new int[n];

        System.out.println("Enter the elements of array");
        for(int i=0;i<n;i++)
        {
            arr[i]=in.nextInt();
        }

        System.out.println("Enter the value of k and threshold");
        int k=in.nextInt();
        int t=in.nextInt();

        Solution obj=new Solution();

        System.out.println("Number of Sub-arrays of Size K and Average Greater than or Equal to Threshold is "+obj.numOfSubarrays(arr,k,t));
    }
}

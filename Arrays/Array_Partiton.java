
import java.util.Scanner;
import java.util.Arrays;

class Solution 
{
    public int arrayPairSum(int[] nums) 
    {
        Arrays.sort(nums);

        int sum=0;

        for(int i=0;i<nums.length;i+=2)
        {
            sum+=nums[i];
        }

        return sum;
    }

    public static void main(String[] args) 
    {
        int n;
        Scanner in=new Scanner(System.in);

        System.out.println("Enter size of array");
        n=in.nextInt();

        int nums[]=new int[n];

        System.out.println("Enter array elements");
        for(int i=0;i<n;i++)
        {
            nums[i]=in.nextInt();
        }

        Solution obj=new Solution();
        int ans=obj.arrayPairSum(nums);

        System.out.println("Maximum Sum = "+ans);
    }
}

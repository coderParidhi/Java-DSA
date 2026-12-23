
import java.util.Scanner;

class Solution 
{
    public int trap(int[] height) 
    {
        int lm=0,hm=0,l=0,h=height.length-1,v=0;

        while(l<=h)
        {
            if(height[l]<=height[h])
            {
                if(lm<=height[l])
                    lm=height[l];
                else
                    v+=lm-height[l];

                l++;
            }
            else
            {
                if(hm<=height[h])
                    hm=height[h];
                else
                    v+=hm-height[h];

                h--;
            }
        }
        return v;
    }

    public static void main(String[] args) 
    {
        int n;
        Scanner in=new Scanner(System.in);

        System.out.println("Enter size of array");
        n=in.nextInt();

        int height[]=new int[n];

        System.out.println("Enter array elements");
        for(int i=0;i<n;i++)
        {
            height[i]=in.nextInt();
        }

        Solution obj=new Solution();
        int ans=obj.trap(height);

        System.out.println("Trapped Rain Water = "+ans);
        sc.close();
    }
}

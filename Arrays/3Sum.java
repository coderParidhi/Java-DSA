import java.util.*;

class Solution 
{
    public List<List<Integer>> threeSum(int[] nums) 
    {
        Arrays.sort(nums);

        Set<List<Integer>> list = new HashSet<>();

        for(int i = 0; i < nums.length-2; i++)
        {
            int j = i+1, k = nums.length-1;

            while(j < k)
            {
                int s = nums[i] + nums[j] + nums[k];

                if(s == 0)
                {
                    list.add(List.of(nums[i], nums[j], nums[k]));
                    j++;
                    k--;
                }
                else if(s < 0)
                    j++;
                else
                    k--;
            }
        }

        return new ArrayList<>(list);
    }
}

public class Main
{
    public static void main(String[] args)
    {
        int[] nums = {-1, 0, 1, 2, -1, -4};

        Solution obj = new Solution();

        List<List<Integer>> result = obj.threeSum(nums);

        System.out.println(result);
    }
}
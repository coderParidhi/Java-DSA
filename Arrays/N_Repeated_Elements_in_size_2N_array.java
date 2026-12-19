
import java.util.HashMap;
import java.util.Arrays;

public class Main {

    public static int repeatedNTimes(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            if (map.containsKey(nums[i])) {
                return nums[i];
            }

            map.put(nums[i], 1);
        }

        return 0;
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 3, 3};

        int result = repeatedNTimes(nums);

        System.out.println("Repeated Element: " + result);
    }
}

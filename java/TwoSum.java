import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Two Sum (2026-12-24)
 *
 * Given an array of integers and a target, return the indices of the
 * two numbers that add up to the target.
 *
 * Approach: one pass with a HashMap storing each value's index; for
 * every element, check whether its complement has already been seen.
 *
 * Time complexity: O(n)
 * Space complexity: O(n)
 */
public class TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> indexByValue = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (indexByValue.containsKey(complement)) {
                return new int[] { indexByValue.get(complement), i };
            }
            indexByValue.put(nums[i], i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        int[] nums = { 2, 7, 11, 15 };
        System.out.println(Arrays.toString(twoSum(nums, 9))); // [0, 1]
    }
}

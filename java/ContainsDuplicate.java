import java.util.HashSet;
import java.util.Set;

/**
 * Contains Duplicate (LeetCode 217)
 *
 * Given an integer array nums, return true if any value appears at
 * least twice in the array, and false if every element is distinct.
 *
 * Approach: Scan the array once, adding each value to a hash set.
 * If a value is already present in the set, a duplicate exists.
 *
 * Time complexity: O(n), where n is the length of nums.
 * Space complexity: O(n) for the hash set.
 */
public class ContainsDuplicate {

    public static boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();

        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 1};
        System.out.println(containsDuplicate(nums1)); // Expected: true

        int[] nums2 = {1, 2, 3, 4};
        System.out.println(containsDuplicate(nums2)); // Expected: false

        int[] nums3 = {1, 1, 1, 3, 3, 4, 3, 2, 4, 2};
        System.out.println(containsDuplicate(nums3)); // Expected: true
    }
}

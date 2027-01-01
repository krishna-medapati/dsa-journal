import java.util.Arrays;

/**
 * Product of Array Except Self
 *
 * Given an integer array nums, return an array answer such that
 * answer[i] is the product of all elements of nums except nums[i].
 * The product of any prefix or suffix fits in a 32-bit integer.
 *
 * Approach: First pass stores the product of all elements to the
 * left of each index. Second pass multiplies by the running product
 * of elements to the right, avoiding division.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1) extra space, excluding the output array
 */
public class ProductOfArrayExceptSelf {

    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];

        int prefixProduct = 1;
        for (int i = 0; i < n; i++) {
            answer[i] = prefixProduct;
            prefixProduct *= nums[i];
        }

        int suffixProduct = 1;
        for (int i = n - 1; i >= 0; i--) {
            answer[i] *= suffixProduct;
            suffixProduct *= nums[i];
        }

        return answer;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 4};
        System.out.println(Arrays.toString(productExceptSelf(nums1)));
        // Expected: [24, 12, 8, 6]

        int[] nums2 = {-1, 1, 0, -3, 3};
        System.out.println(Arrays.toString(productExceptSelf(nums2)));
        // Expected: [0, 0, 9, 0, 0]
    }
}

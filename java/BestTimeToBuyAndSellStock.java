/**
 * Best Time to Buy and Sell Stock (LeetCode 121)
 *
 * Given an array prices where prices[i] is the price of a stock on day i,
 * find the maximum profit from one buy followed by one later sell.
 * Return 0 if no profit is possible.
 *
 * Approach: Track the lowest price seen so far. For each day, the best
 * profit from selling that day is price minus the lowest earlier price;
 * keep the maximum over all days.
 *
 * Time complexity: O(n), where n is the length of prices.
 * Space complexity: O(1).
 */
public class BestTimeToBuyAndSellStock {

    public static int maxProfit(int[] prices) {
        int lowestPrice = Integer.MAX_VALUE;
        int bestProfit = 0;

        for (int price : prices) {
            lowestPrice = Math.min(lowestPrice, price);
            bestProfit = Math.max(bestProfit, price - lowestPrice);
        }

        return bestProfit;
    }

    public static void main(String[] args) {
        int[] prices1 = {7, 1, 5, 3, 6, 4};
        System.out.println(maxProfit(prices1)); // Expected: 5

        int[] prices2 = {7, 6, 4, 3, 1};
        System.out.println(maxProfit(prices2)); // Expected: 0

        int[] prices3 = {2, 4, 1};
        System.out.println(maxProfit(prices3)); // Expected: 2
    }
}

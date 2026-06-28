// Time Complexity:  O(n^2) - check every pair of buy/sell days
// Space Complexity: O(1) - only a variable for max profit

public class BestTimeToBuyAndSellStockBrute {

    /**
     * Brute Force: Try every possible pair (buy day i, sell day j) where j > i.
     * Track the maximum profit seen across all pairs.
     */
    public int maxProfit(int[] prices) {
        int maxProfit = 0;

        for (int i = 0; i < prices.length - 1; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                int profit = prices[j] - prices[i]; // sell at j, buy at i
                if (profit > maxProfit) {
                    maxProfit = profit;
                }
            }
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        BestTimeToBuyAndSellStockBrute sol = new BestTimeToBuyAndSellStockBrute();

        int[] prices1 = {7, 1, 5, 3, 6, 4};
        System.out.println(sol.maxProfit(prices1)); // Expected: 5 (buy at 1, sell at 6)

        int[] prices2 = {7, 6, 4, 3, 1};
        System.out.println(sol.maxProfit(prices2)); // Expected: 0 (prices only fall)
    }
}

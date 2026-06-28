// Time Complexity:  O(n) - single pass tracking running minimum
// Space Complexity: O(1) - only two variables

public class BestTimeToBuyAndSellStockOptimal {

    /**
     * Optimal: Single pass — track the minimum price seen so far (best buy day).
     * At each step, compute the profit if we sold today and update the max profit.
     * Key insight: we never need to look back more than the current minimum.
     */
    public int maxProfit(int[] prices) {
        int minPrice  = Integer.MAX_VALUE; // best buy price seen so far
        int maxProfit = 0;

        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price; // found a cheaper buy day
            } else if (price - minPrice > maxProfit) {
                maxProfit = price - minPrice; // selling today beats our best profit
            }
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        BestTimeToBuyAndSellStockOptimal sol = new BestTimeToBuyAndSellStockOptimal();

        int[] prices1 = {7, 1, 5, 3, 6, 4};
        System.out.println(sol.maxProfit(prices1)); // Expected: 5

        int[] prices2 = {7, 6, 4, 3, 1};
        System.out.println(sol.maxProfit(prices2)); // Expected: 0
    }
}

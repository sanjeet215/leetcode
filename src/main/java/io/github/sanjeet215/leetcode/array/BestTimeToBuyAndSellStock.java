package io.github.sanjeet215.leetcode.array;

/**
 * LC 121 - Best Time to Buy and Sell Stock.
 * <p>
 * https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 * <p>
 * Given {@code prices} where prices[i] is the price on day i, choose a single day to buy and a
 * different later day to sell. Return the maximum profit, or 0 if no profit is possible.
 * {@code prices} has 1 to 100,000 elements, each in [0, 10,000].
 * <p>
 * Pattern: TODO. Key idea: TODO.
 * <p>
 * Time: O(?). Space: O(?).
 */
public class BestTimeToBuyAndSellStock {

    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int price : prices) {
            minPrice = Math.min(price, minPrice);           // cheapest buy so far
            maxProfit = Math.max(price-minPrice, maxProfit);          // best if we sell today
        }
        return maxProfit;
    }
}
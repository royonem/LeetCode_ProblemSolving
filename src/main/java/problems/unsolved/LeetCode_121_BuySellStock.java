package problems.unsolved;

/*
You are given an array prices where prices[i] is the price of a given stock on the ith day.
You want to maximize your profit by choosing a single day to buy one stock and
choosing a different day in the future to sell that stock.
Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.
Input: prices = [7,1,5,3,6,4] [3, 4, 2, 7, 1, 9] [3, 1, 7, 2, 4, 5] [4 2 9 3 6 5 1 3 7] [7 3 4 9 1 1 8]
[2 7 3 9 4 5 6] [8 9 6 9 2 4 1 2] [8 9 2 3 3 4 1 2] [7 9 1 1 1 1] [7 9 1 1 1 8] [8 8 8 1 9 2 2 2]
Output: 5
Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.
Note that buying on day 2 and selling on day 1 is not allowed because you must buy before you sell.
 */
/*
Thought process: gonna try and go fast using double for even if not optimal.
// not sure if two pointers work because i cant sort it
// this actually works just highly inefficient based on the array size
// is some form of two pointer the way? Also visualizing stacks
// okay yeah basically if a higher profit is already decided i dont need to rerun parts of the array
 */
public class LeetCode_121_BuySellStock {
    public int maxProfitDoubleForTimeout(int[] prices) {
        int maxProfit = 0;
        int profit;
        for (int i = 0; i < prices.length - 1; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                profit = prices[j] - prices[i];
                if (profit > maxProfit) {
                    maxProfit = profit;
                }
            }
        }
        return maxProfit;
    }

    // idk
    public int maxProfit2(int[] prices) {
        int bestBuy = Integer.MAX_VALUE;
        int bestSell = Integer.MIN_VALUE;
        int left = 0;
        int right = prices.length - 1;
        while (left < right) {
            int buyDay = prices[left];
            int sellDay = prices[right];
            if (buyDay < bestBuy) {
                bestBuy = Math.min(prices[left], bestBuy);
            }
            left++;

            if (sellDay > bestSell) {
                bestSell = Math.max(prices[right], bestSell);
            }
            right--;
        }
        return bestSell - bestBuy;
    }

    public static int maxProfit(int[] prices) {
        int bestBuyProfit = Integer.MIN_VALUE;
        int bestSellProfit = Integer.MIN_VALUE;
        int bestBuyDay = 0;
        int bestSellDay = prices.length - 1;
        int bestBuyPrice;
        int bestSellPrice;
        int maxProfit = 0;

        // [7,1,5,3,6,4] [2, 1, 2, 0, 1]
        int end = prices.length - 1;
        for (int i = 0; i < prices.length - 1; i++) {
            System.out.println("new first for loop");
            System.out.println(i);
            for (int j = i + 1; j < prices.length; j++) {
                System.out.println("");
                System.out.println("new second for loop");
                if (prices[j] - prices[i] > bestSellProfit) {
                    bestSellDay = j;
                    bestSellProfit = prices[j] - prices[i];
                    bestSellPrice = prices[j];
                    System.out.println("best sell day = " + bestSellDay);
                    System.out.println("best sell profit = " + bestSellProfit);
                    System.out.println("best sell price = " + bestSellPrice);
                }
                if (prices[end] - prices[j-1] > bestBuyProfit) {
                    bestBuyDay = j-1;
                    bestBuyProfit = prices[end] - prices[j-1];
                    bestBuyPrice = prices[j-1];
                    System.out.println("best buy day = " + bestBuyDay);
                    System.out.println("best buy profit = " + bestBuyProfit);
                    System.out.println("best buy price = " + bestBuyPrice);
                }
            }
            bestBuyProfit = Integer.MIN_VALUE;
            bestSellProfit = Integer.MIN_VALUE;
            if (bestBuyDay < bestSellDay) {
                return Math.max(prices[bestSellDay] - prices[bestBuyDay], 0);
            } else {
                i += bestSellDay - 1;
            }
        }
        return 0;
    }
}

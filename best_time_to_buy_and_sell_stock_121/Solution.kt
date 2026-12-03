package best_time_to_buy_and_sell_stock_121

class Solution {

    fun maxProfit(prices: IntArray): Int {

        var minPrice = prices[0]
        var maxProfit = 0

        for (price in prices) {

            val profit = price - minPrice
            maxProfit = maxOf(maxProfit, profit)
            minPrice = minOf(minPrice, price)
        }

        return maxProfit
    }
}
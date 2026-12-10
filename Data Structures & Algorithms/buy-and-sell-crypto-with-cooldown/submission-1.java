class Solution {
    public int maxProfit(int[] prices) {
        int[] hold = new int[prices.length];
        int[] sold = new int[prices.length];
        int[] rest = new int[prices.length];

        hold[0] = -prices[0];
        sold[0] = 0;
        rest[0] = 0;

        for (int i = 1; i < prices.length; i++) {
            hold[i] = Math.max(hold[i - 1], rest[i - 1] - prices[i]);
            sold[i] = hold[i - 1] + prices[i];
            rest[i] = Math.max(sold[i - 1], rest[i - 1]);
        }

        return Math.max(sold[prices.length - 1], rest[prices.length - 1]);
    }
}

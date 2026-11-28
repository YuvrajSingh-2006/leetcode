import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int minPrice = Integer.MAX_VALUE;
        int maxFactor = 0;

        for (int[] item : items) {
            minPrice = Math.min(minPrice, item[1]);
            maxFactor = Math.max(maxFactor, item[0]);
        }

        int[] freq = new int[maxFactor + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        int[] gain = new int[maxFactor + 1];

        for (int f = 1; f <= maxFactor; f++) {
            for (int multiple = f; multiple <= maxFactor; multiple += f) {
                gain[f] += freq[multiple];
            }
            gain[f]--; 
        }

        TreeMap<Integer, Long> bonus = new TreeMap<>();

        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

            if (price < 2L * minPrice && gain[factor] > 0) {
                bonus.put(price,
                    bonus.getOrDefault(price, 0L) + gain[factor]);
            }
        }

        long remaining = budget;
        long answer = 0;

        for (Map.Entry<Integer, Long> entry : bonus.entrySet()) {
            int price = entry.getKey();
            long count = entry.getValue();

            long take = Math.min(count, remaining / price);

            answer += take * 2;
            remaining -= take * price;
        }

        answer += remaining / minPrice;

        return (int) answer;
    }
}
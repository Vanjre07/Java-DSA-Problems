import java.util.*;


/**
 * Problem: Minimum Change at the Market
 *
 * Chef must buy one item from each stall. He has an unlimited number of Rs. 5
 * notes and initially has C Rs. 1 coins. For each item, he may pay with any
 * combination of notes and coins whose total is at least the item's price.
 * If he overpays, the shopkeeper returns the difference in Rs. 1 coins. These
 * coins are added to Chef's purse and may be used at later stalls.
 *
 * Choose the order of the stalls and the payments to minimize the total change
 * received.
 *
 * Input:
 *   The first line contains N and C (1 <= N <= 100,000; 0 <= C <= 1,000,000,000).
 *   The second line contains N prices P[i] (1 <= P[i] <= 1,000,000,000).
 *
 * Output:
 *   Print the minimum total change, in rupees.
 *
 * Sample 1
 * Input:
 *   3 2
 *   7 4 8
 * Output:
 *   3
 * Explanation: In the order 7, 4, 8, pay exactly for 7 using a Rs. 5 note
 * and two coins. For 4, pay Rs. 5 and receive one coin. For 8, pay Rs. 10
 * and receive two coins. The total change is 3 rupees.
 *
 * Sample 2
 * Input:
 *   2 1
 *   3 4
 * Output:
 *   3
 */
public class Minimum_Change_at_the_Market {

    /**
     * Returns the minimum total change. A price with remainder r modulo 5
     * requires r coins for exact payment; if Chef has fewer, the next multiple
     * of 5 payment returns 5-r coins. Processing remainders in ascending order
     * is optimal because it spends the fewest currently held coins first.
     */
    public static long change(int[] stalls, int initialCoins) {
        int n = stalls.length;
        List<Integer> list = new ArrayList<>();
        for(long cost : stalls){
            int r = (int)cost % 5;
            if(r > 0){
                list.add(r);
            }
        }
        Collections.sort(list);

        int left = 0;
        int right = list.size() - 1;
        long totalchange = 0;
        while(left <= right){
            if(initialCoins >= list.get(left)){
                initialCoins -= list.get(left);
                left++;
            }
            else{
                int change = 5 - list.get(right);
                totalchange += change;
                initialCoins += change;
                right--;
            }
        }
        return totalchange;
    }

    public static void main(String[] args) {
        System.out.println(change(new int[]{7, 4, 8},2)); // Output: 3
        System.out.println(change( new int[]{3, 4},2));
    }
}

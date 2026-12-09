
import java.util.*;

public class Balanced_Bead_Partitioning {

    /*
     * Problem Statement:
     *
     * Given an array of beads representing different colours,
     * divide the array into consecutive pieces.
     *
     * Each piece must have a length between A and B (inclusive).
     *
     * Rules:
     * 1. If every colour in a piece appears an even number
     *    of times, the piece is balanced and its cost is 1.
     * 2. Otherwise, the piece is unbalanced and its cost is P.
     * 3. Two unbalanced pieces cannot appear consecutively.
     * 4. If no valid partition is possible, return -1.
     *
     * Objective:
     * Minimize the total partition cost.
     */

    public static int minCost(int[] nums, int A, int B, int P) {

        int n = nums.length;

        int[][] DP = new int[n][2];

        for (int[] row : DP)
            Arrays.fill(row, -1);

        int ans = solve(0, 0, nums, A, B, P, DP);

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

    public static int solve(int index, int previous, int[] nums,
                            int A, int B, int P, int[][] DP) {

        if (index == nums.length)
            return 0;

        if (DP[index][previous] != -1)
            return DP[index][previous];

        int ans = Integer.MAX_VALUE;

        Map<Integer, Integer> map = new HashMap<>();

        boolean balanced = true;

        for (int i = index; i < nums.length && i < index + B; i++) {

            int length = i - index + 1;

            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);

            balanced = true;

            for (int count : map.values()) {
                if (count % 2 != 0) {
                    balanced = false;
                    break;
                }
            }

            if (length < A)
                continue;

            // Case 1: Current piece is balanced
            if (balanced) {

                int next = solve(i + 1, 0, nums, A, B, P, DP);

                if (next != Integer.MAX_VALUE) {
                    int cost = 1 + next;
                    ans = Math.min(ans, cost);
                }
            }

            // Case 2: Current piece is unbalanced
            else if (previous == 0) {

                int next = solve(i + 1, 1, nums, A, B, P, DP);

                if (next != Integer.MAX_VALUE) {
                    int cost = P + next;
                    ans = Math.min(ans, cost);
                }
            }
        }

        return DP[index][previous] = ans;
    }

    public static void main(String[] args) {

        // Sample Test Case
        int[] nums = {7, 7};

        int A = 1;
        int B = 2;
        int P = 5;

        System.out.println(minCost(nums, A, B, P));
    }
}

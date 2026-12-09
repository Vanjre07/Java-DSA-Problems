
import java.util.*;

/*
 * Problem Statement:
 *
 * You are given N chambers, each containing a resonance crystal.
 * The activation requirement of each chamber is represented by
 * an integer array C[].
 *
 * You are also given an integer K, representing the minimum
 * number of chambers that must be activated.
 *
 * Initially, the resonance level is 0.
 *
 * Rules:
 * 1. You can choose chambers in any order.
 * 2. A chamber can be activated if the current resonance level
 *    is greater than or equal to its requirement C[i].
 * 3. If the current resonance level is insufficient, you can
 *    generate additional pulses.
 * 4. Each pulse increases the resonance level by 1.
 * 5. After activating a chamber, the resonance level increases by 1.
 *
 * Task:
 * Find the minimum number of additional pulses required to
 * activate at least K chambers.
 *
 * Sample Test Case 1:
 * Input:
 * 6
 * 1 2 3 4 5 6
 * 3
 *
 * Output:
 * 1
 *
 * Sample Test Case 2:
 * Input:
 * 3
 * 0 100 1000
 * 1
 *
 * Output:
 * 0
 */

public class Chamber_Resonance_Crystal {

    public static int Resonance(int[] nums, int k) {

        int n = nums.length;

        Arrays.sort(nums);

        int level = 0;
        int pulses = 0;

        for(int i = 0; i < k; i++) {

            if(level < nums[i]) {

                pulses += nums[i] - level;
                level = nums[i];

            }

            level++;
        }

        return pulses;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] nums = new int[n];

        for(int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        System.out.println(Resonance(nums, k));

        sc.close();
    }
}

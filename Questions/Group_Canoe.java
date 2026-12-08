/*
 * GROUP CANOE — MINIMUM WEIGHT DIFFERENCE
 *
 * You are given an array of [family ID, weight] pairs. Assign every person
 * to one of two groups: Front or Back.
 *
 * Rules:
 *   1. Front can contain at most one person from each family.
 *   2. Back can contain any number of people from the same family.
 *   3. Minimize the absolute difference between the groups' total weights.
 *
 * Return the smallest possible difference.
 *
 * EXAMPLE 1
 *   Input:  {{1, 5}}
 *   Output: 5
 *   Put the person in Back. The difference is |0 - 5| = 5.
 *
 * EXAMPLE 2
 *   Input:  {{1, 3}, {1, 3}, {2, 5}, {2, 1}}
 *   Output: 4
 *   Put weights 3 and 1 in Front (total 4), and the remaining weights
 *   3 and 5 in Back (total 8). The difference is |4 - 8| = 4.
 *
 * IMPORTANT
 *   Do not restrict Front's total weight to at most half of the overall
 *   weight. Since Front allows at most one person per family, the remaining
 *   people in Back cannot always be swapped into Front.
 *
 * Find a valid assignment that achieves the smallest possible difference.
 */
import java.util.*;
public class Group_Canoe {

    public static long Canoe(int[][]nums){
        int n = nums.length;
        Map<Integer,List<Integer>> map = new HashMap<>();
        for(int i = 0; i < n; i++){
            int family = nums[i][0];
            int weight = nums[i][1];

            map.putIfAbsent(family,new ArrayList<>());
            map.get(family).add(weight);
        }

        List<List<Integer>> list = new ArrayList<>(map.values());
        int size = list.size();
        long total = 0;

        for(int i = 0; i < n; i++){
            total += nums[i][1];
        }

        int target = (int)(total / 2);

        long[][]DP = new long[size][target + 1];

        for(long []row : DP)
            Arrays.fill(row,-1);

        return solve(0,0,list,total,DP);
    }

    public static long solve(int index,int sum,List<List<Integer>> list,long total,long[][]DP){
        if(index == list.size())
            return Math.abs(total - 2L * sum);

        if(DP[index][sum] != -1)
            return DP[index][sum];

        long NotTake = solve(index + 1,sum,list,total,DP);
        long Take = Long.MAX_VALUE;

        for(int weight : list.get(index)){
            if(sum + weight <= total / 2){
                Take = solve(index + 1,sum + weight,list,total,DP);
            }
        }
        return DP[index][sum] = Math.min(Take,NotTake);
    }
    public static void main(String[] args) {
        int[][] example1 = {
                {1, 5}
        };
        int[][] example2 = {
                {1, 3},
                {1, 3},
                {2, 5},
                {2, 1}
        };

        System.out.println("Example 1 minimum difference: " + Canoe(example1));
        System.out.println("Example 2 minimum difference: " + Canoe(example2));
    }
}

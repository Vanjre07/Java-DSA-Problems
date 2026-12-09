import java.util.*;

/*
 * Problem 2: Arranging Singers in Rows
 *
 * You are given N singers, each having a height represented
 * by an integer array H[].
 *
 * You are also given two integers:
 * W = Maximum number of singers allowed in each row.
 * G = Minimum required height difference between consecutive rows.
 *
 * Conditions:
 * 1. Each row can contain at most W singers.
 * 2. Some singers can be skipped.
 * 3. The difference between the shortest singer in the
 *    current row and the tallest singer in the previous
 *    row must be at least G.
 * 4. Find the maximum number of rows that can be formed.
 *
 * Sample Test Case 1:
 * Input:
 * 6
 * 1 2 3 4 5 6
 * 2
 * 1
 *
 * Output: 3
 *
 * Sample Test Case 2:
 * Input:
 * 5
 * 1 2 3 4 5
 * 2
 * 2
 *
 * Output: 2
 */

public class Arranging_Singers_in_Rows {
    public static int Singers(int[]nums,int w,int g){
        int n = nums.length;
        Arrays.sort(nums);
        int rows = 0;
        int i = 0;

        while(i + w <= n){
            int last = i + w - 1;
            int tallest = nums[last];
            rows++;
            i = last + 1;

            while(i < n && nums[i] < (long)tallest + g) i++;
        }
        return rows;
    }
    public static void main(String[] args) {
        int[]H = {1, 2, 3, 4, 5,6};
        int W = 2;
        int G = 1;
        System.out.print(Singers(H,W,G));
    }
}

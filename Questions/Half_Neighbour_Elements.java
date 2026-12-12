import java.util.*;
public class Half_Neighbour_Elements {

    /*
    Problem statement
You are given an array arr of N integers. An element at index i is special if it is equal to half of its previous element or
half of its next element:
arr[i] × 2 = arr[i −1] or arr[i] × 2 = arr[i+1].

Check only neighbours that exist. Print the number of special elements.
Input: N, followed by N space-separated integers.
Output: One integer.
Constraints: 1 ≤ N ≤ 10, 1 ≤ arr[i] ≤ 10.

Sample
Input: 5
8 4 2 10 5
Output: 3
Explanation: 4 is half of 8, 2 is half of 4, and 5 is half of 10.
     */
    public static int Half(int[]nums){
        int n = nums.length;
        int count = 0;

        for(int i = 0; i < n - 1; i++){
            if(nums[i] == 2 * nums[i + 1] || nums[i] == (nums[i + 1]/2)){
                count++;
            }
        }
        return count;
    }

        /*
        public static int Half(int[]num){
        int n = nums.length;
        int count = 0;
        for(int i = 0; i < n; i++){
            if(i < 0 && nums[i] * 2 == nums[i - 1] || i < n - 1 && nums[i] * 2  == nums[i + 1]) count++;
            }
            return count;
        }
         */


    public static void main(String[] args) {
        int[]nums = {8, 5, 2, 10, 5};
        System.out.print(Half(nums));
    }
}

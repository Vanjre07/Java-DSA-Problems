import java.util.*;

/*
 * PHOTO FRAME
 *
 * You have N photographs of the same height. Photograph i has score S[i]
 * and width W[i]. A frame holds photographs side by side with a total width
 * of at most L.
 *
 * Choose exactly two different photographs that fit together in the frame
 * and print the largest possible total score. If no pair fits, print -1.
 *
 * INPUT
 *   First line:  N L
 *   Second line: N scores
 *   Third line:  N widths
 *
 * OUTPUT
 *   The largest total score of a fitting pair, or -1 if no pair fits.
 *
 * CONSTRAINTS
 *   2 <= N <= 20000
 *   1 <= S[i], W[i] <= 1000000
 *   1 <= L <= 2000000
 *
 * EXAMPLE 1
 *   Input:
 *     4 9
 *     7 10 4 6
 *     5 6 3 4
 *   Output: 14
 *
 * EXAMPLE 2
 *   Input:
 *     4 6
 *     7 10 4 6
 *     5 6 3 4
 *   Output: -1
 *
 * EXAMPLE 3
 *   Input:
 *     3 4
 *     8 8 1
 *     2 2 2
 *   Output: 16
 */
public class Photo_Frame {
    public static int Photo(int n,int l,int[]score,int[]width){
        int best = -1;

        for(int i = 0; i < score.length - 1; i++){
            for(int j = i + 1; j < score.length; j++){
                if(width[i] + width[j] <= l)
                    best = Math.max(best,score[i] + score[j]);
            }
        }
        return best;
    }

    static class Pair{
        int width;
        int score;

        Pair(int width,int score){
            this.width = width;
            this.score = score;
        }
    }
    public static int Optimal(int n,int l,int[]score,int[]width){
        Pair[]arr = new Pair[n];

        for(int i = 0; i < n; i++)
            arr[i] = new Pair(width[i],score[i]);

        Arrays.sort(arr,(a,b) -> Integer.compare(a.width,b.width));

        int left = 0;
        int right = n - 1;
        int best = -1;
        int max = 0;
        int[]Prefix = new int[n];
        Prefix[0] = arr[0].score;
        for(int i = 1; i < n; i++){
            Prefix[i] = Math.max(Prefix[i - 1],arr[i].score);
        }

        while(left < right){
            if(arr[left].width + arr[right].width <= l){
                max = Prefix[left];
                best = Math.max(best,max + arr[right].score);
                left++;
            }
            else right--;
        }
        return best;
    }
    public static void main(String[] args) {

    }
}

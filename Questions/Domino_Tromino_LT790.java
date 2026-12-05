import java.util.*;
public class Domino_Tromino_LT790 {


        public static final int MOD = 1_000_000_007;

        public int numTilings(int n) {
            int[] dp = new int[n + 1];
            Arrays.fill(dp, -1);
            return solve(n, dp);
        }

        public static int solve(int n, int[] dp) {
            if (n == 0 || n == 1) return 1;
            if (n == 2) return 2;
            if (dp[n] != -1) return dp[n];

            long ans = 2L * solve(n - 1, dp) + solve(n - 3, dp);
            return dp[n] = (int) (ans % MOD);
        }

    public static void main(String[] args) {

    }
}

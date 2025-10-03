public class BurstBalloons {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        // Extend nums by adding 1 at both ends for easier calculation
        int[] balloons = new int[n + 2];
        balloons[0] = 1;
        balloons[n + 1] = 1;
        for (int i = 0; i < n; i++) {
            balloons[i + 1] = nums[i];
        }

        // dp[i][j] will hold the max coins that can be obtained
        // by bursting balloons between i and j (exclusive)
        int[][] dp = new int[n + 2][n + 2];

        for (int length = 1; length <= n; length++) {
            for (int left = 1; left <= n - length + 1; left++) {
                int right = left + length - 1;
                // Try bursting balloon k last between left and right
                for (int k = left; k <= right; k++) {
                    int coins = balloons[left - 1] * balloons[k] * balloons[right + 1];
                    coins += dp[left][k - 1] + dp[k + 1][right];
                    dp[left][right] = Math.max(dp[left][right], coins);
                }
            }
        }

        return dp[1][n];
    }

    // Example usage
    public static void main(String[] args) {
        BurstBalloons solution = new BurstBalloons();
        int[] balloons = {3, 1, 5, 8};
        System.out.println(solution.maxCoins(balloons));  // Output: 167
    }
}

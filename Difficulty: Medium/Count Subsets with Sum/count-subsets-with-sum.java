class Solution {
    int perfectSum(int[] arr, int target) {
        int n = arr.length;
        int mod = 1000000007;

        int[] dp = new int[target + 1];
        dp[0] = 1;

        for (int i = 0; i < n; i++) {
            for (int j = target; j >= 0; j--) {
                if (arr[i] <= j) {
                    dp[j] = (dp[j] + dp[j - arr[i]]) % mod;
                }
            }
        }

        return dp[target];
    }
}
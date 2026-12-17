
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        int ans = 1;

        for (int i = 1; i < n; i++) {
            int d = nums[i] - nums[i - 1];

            if (i > 1 && d == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }

            ans = Math.max(ans, left[i]);
        }

        if (ans == n) return n;

        ans++;

        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            int d = nums[i + 1] - nums[i];

            if (i < n - 2 && d == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        for (int i = 1; i < n - 1; i++) {
            int d = nums[i + 1] - nums[i - 1];

            if (d % 2 != 0) continue;

            int diff = d / 2;

            if (left[i - 1] >= 2 &&
                nums[i - 1] - (i >= 2 ? nums[i - 2] : nums[i - 1]) == diff) {
                ans = Math.max(ans, left[i - 1] + 2);
            }

            if (right[i + 1] >= 2 &&
                nums[i + 2 < n ? i + 2 : i + 1] - nums[i + 1] == diff) {
                ans = Math.max(ans, right[i + 1] + 2);
            }

            if (i >= 2 && i + 2 < n &&
                nums[i - 1] - nums[i - 2] == diff &&
                nums[i + 2] - nums[i + 1] == diff) {
                ans = Math.max(ans,
                    left[i - 1] + right[i + 1] + 1);
            }
        }

        return ans;
    }
}

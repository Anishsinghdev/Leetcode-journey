class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[] leftRun = new int[n];
        int[] rightRun = new int[n];
        leftRun[0] = 1;
        rightRun[n - 1] = 1;

        for (int i = 1; i < n; i++) {
            leftRun[i] = (i > 1 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) 
                         ? leftRun[i - 1] + 1 : 2;
        }
        for (int i = n - 2; i >= 0; i--) {
            rightRun[i] = (i < n - 2 && nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) 
                          ? rightRun[i + 1] + 1 : 2;
        }

        int best = Math.max(rightRun[1] + 1, leftRun[n - 2] + 1);
        for (int i = 1; i < n - 1; i++) {
            best = Math.max(best, Math.max(leftRun[i - 1] + 1, rightRun[i + 1] + 1));
            int gap = nums[i + 1] - nums[i - 1];
            if (gap % 2 == 0) {
                int step = gap / 2;
                int total = 3;
                if (i - 1 > 0 && nums[i - 1] - nums[i - 2] == step) total += leftRun[i - 1] - 1;
                if (i + 1 < n - 1 && nums[i + 2] - nums[i + 1] == step) total += rightRun[i + 1] - 1;
                best = Math.max(best, total);
            }
        }
        return best;
    }
}

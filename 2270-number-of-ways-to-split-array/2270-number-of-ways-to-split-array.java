class Solution {
    public int waysToSplitArray(int[] nums) {
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        int validSplits = 0;

        // Loop nums.length - 1 tak hi chalega kyunki right side mein kam se kam 1 element hona chahiye
        for (int i = 0; i < nums.length - 1; i++) {
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;

            if (leftSum >= rightSum) {
                validSplits++;
            }
        }

        return validSplits;
    }
}

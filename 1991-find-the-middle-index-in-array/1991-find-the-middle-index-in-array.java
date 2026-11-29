class Solution {
    public int findMiddleIndex(int[] nums) {
        int left = 0;
        int totalsum = calculatesum(nums);
        for(int i=0;i<nums.length;i++){
            int right_sum = totalsum - left - nums[i];
            if(left == right_sum){
                return i;
            }
            left+=nums[i];
        }
        return -1;
    }

    public static int calculatesum(int[] nums){
        int sum = 0;
        for(int num:nums){
            sum+=num;
        }
        return sum;
    }
}
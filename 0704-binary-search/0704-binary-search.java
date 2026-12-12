class Solution {
    public static int solvebin(int[] nums, int target ,int start,int end){
        if(start>end){
            return -1;
        }
        int mid = start+(end-start)/2;
        if(nums[mid] == target){
            return mid;
        }
        else if(nums[mid]>target){
            end = mid-1;
           
        }
        else{
             start = mid+1;
        }
        return solvebin(nums,target,start,end);

    }
    public int search(int[] nums, int target) {
        int start = 0;
        int end  = nums.length-1;
        int ans = solvebin(nums,target,start,end);
        return ans;
    }
}
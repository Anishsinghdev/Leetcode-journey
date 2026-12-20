class Solution {

    public static void solve(int[] nums , int indx ,  List<Integer> output , List<List<Integer>> ans){

    

    if(indx >= nums.length){
        ans.add(new ArrayList<>(output));
        return;
    }
    int currval = nums[indx];
    output.add(currval);
    // includeans
    solve(nums , indx+1 , output ,ans);
    //backtracking
    output.remove(output.size()-1);

    while(indx+1<nums.length && nums[indx] == nums[indx+1]){
        indx++;

    }
    // exclude
    solve(nums , indx+1 ,output , ans);
}
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
         List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>();
        int indx = 0;
        solve(nums , indx , output , ans);
        return ans;
    }
}
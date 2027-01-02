class Solution {
    public int subarrayBitwiseORs(int[] arr) {
        Set<Integer> prev = new HashSet<>();
        Set<Integer> curr = new HashSet<>();
        Set<Integer> result = new HashSet<>();

        for(int i = 0;i<arr.length;i++){

            for(int x:prev){
                curr.add(x|arr[i]);
                result.add(x|arr[i]);
            }
            curr.add(arr[i]);
            result.add(arr[i]);

            prev = curr;
            curr = new HashSet<>();
        }
        return result.size();
    }
}
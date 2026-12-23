class Solution {
    public static void solve(String digits , String[] mapping , StringBuilder output ,List<String>ans , int index){
        if(index>=digits.length()){
            ans.add(output.toString());
            return;
        }

        int value = digits.charAt(index) - '0';
        String mappingstring = mapping[value];


        for(int i=0;i<mappingstring.length();i++){
            output.append(mappingstring.charAt(i));

            solve(digits , mapping , output , ans , index+1);
            // backtracking
            output.deleteCharAt(output.length()-1);
        }
    }
    public List<String> letterCombinations(String digits) {
        String[] mapping = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        StringBuilder output = new StringBuilder();
        List<String> ans = new ArrayList<>();
        int index = 0;
        solve(digits , mapping , output , ans ,index);
        return ans;
        
    }
}
class Solution {
    public static void solve(String digits ,List<String> ans,StringBuilder output ,String[]mapping , int index ){
        if(index >= digits.length()){
            ans.add(output.toString());
            return ;
        }
        int digit = digits.charAt(index) - '0';
        String letter = mapping[digit];

        // try every letter choice;
        for(int i=0;i<letter.length();i++){
            output.append(letter.charAt(i));

            solve(digits , ans , output , mapping , index+1);

            output.deleteCharAt(output.length()-1);
        }
    }
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        StringBuilder output = new StringBuilder();
         if (digits == null || digits.length() == 0) {
            return ans;
        }
        String[] mapping = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        solve(digits , ans , output , mapping , 0);
        return ans;
        
    }
}
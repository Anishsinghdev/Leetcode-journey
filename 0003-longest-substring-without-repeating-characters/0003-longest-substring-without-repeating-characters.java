class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character,Integer> map = new HashMap<>();
        int ans = 0;
        int left =0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
            while(map.get(ch)>1){
                char leftchar = s.charAt(left);
                map.put(leftchar , map.getOrDefault(leftchar,0)-1);
                left++;
            }
            ans = Math.max(ans,i-left+1);
        }
        return ans;
        
    }
}
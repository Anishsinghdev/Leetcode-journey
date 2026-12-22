class Solution {
    public int divisorSubstrings(int num, int k) {
        String snumber = String.valueOf(num);
        String divideby = "";

        
        for (int i = 0; i < k; i++) {
            divideby += snumber.charAt(i);
        }

        int count = 0;

        for (int right = k; right <= snumber.length(); right++) {
            int subNum = Integer.parseInt(divideby);

            
            if (subNum != 0 && num % subNum == 0) {
                count++;
            }

            
            if (right < snumber.length()) {
                divideby = divideby.substring(1) + snumber.charAt(right);
            }
        }

        return count;
    }
}

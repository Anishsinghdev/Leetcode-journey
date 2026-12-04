class Solution {
    public int largestInteger(int num) {
        PriorityQueue<Integer>oddheap = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer>evenheap = new PriorityQueue<>(Collections.reverseOrder());

        String numstr = String.valueOf(num);
        for(char ch : numstr.toCharArray()){
            int digit = ch -'0';
            if(digit %2==0){
                evenheap.offer(digit);
            }else{
                oddheap.offer(digit);
            }
        }
        int result = 0;
        for(int ch : numstr.toCharArray()){
            int digit = ch -'0';
            result *=10;
            if(digit%2==1){
                result += oddheap.poll();
            }
            else{
                result += evenheap.poll();
            }
        }
        return result;
        
    }
}
class Solution {
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for(int num:gifts){
            maxHeap.add(num);
        }
        for(int i=0;i<k;i++){
            int maxpile = maxHeap.poll();
            int remaining = (int) Math.sqrt(maxpile);
            maxHeap.add(remaining);
        }
        long totalgifts = 0;
        while(!maxHeap.isEmpty()){
            totalgifts += maxHeap.poll();
        }
        return totalgifts;
    }
}
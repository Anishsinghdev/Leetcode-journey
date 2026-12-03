class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for(int num:stones){
            maxHeap.add(num);
        }
        while(maxHeap.size()>1){
            int frist = maxHeap.poll();
            int second = maxHeap.poll();
            if(frist != second){
                maxHeap.add(frist-second);
            }
        }
        return maxHeap.isEmpty() ? 0: maxHeap.poll();
    }
}
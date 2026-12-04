import java.util.PriorityQueue;

class Solution {
    public int minimumOperations(int[] nums) {
        
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        
        
        for (int num : nums) {
            if (num > 0) {
                minHeap.offer(num);
            }
        }
        
        int operations = 0;
        int subtractedSoFar = 0;
        
        while (!minHeap.isEmpty()) {
            int smallest = minHeap.poll();
            int currentVal = smallest - subtractedSoFar;
            
            if (currentVal > 0) {
                operations++;
                subtractedSoFar += currentVal;
            }
        }
        
        return operations;
    }
}

import java.util.*;

class Solution {
    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {
        // Available servers ke IDs ko sorted order mein rakhne ke liye
        TreeSet<Integer> available = new TreeSet<>();
        for (int i = 0; i < k; i++) {
            available.add(i);
        }

        // Busy servers ko [freeTime, serverID] ke roop mein store karne ke liye (Min-Heap based on freeTime)
        PriorityQueue<int[]> busy = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        int[] count = new int[k];
        int maxRequests = 0;

        for (int i = 0; i < arrival.length; i++) {
            int startTime = arrival[i];
            int endTime = startTime + load[i];

            // 1. Jo servers current request ke arrival time tak free ho chuke hain, unhe wapas available mein daalein
            while (!busy.isEmpty() && busy.peek()[0] <= startTime) {
                available.add(busy.poll()[1]);
            }

            // 2. Agar koi bhi server free nahi hai, toh request drop ho jayegi
            if (available.isEmpty()) {
                continue;
            }

            // 3. (i % k) ya usse bada agla available server dhoondhein (Circular wrap-around ke saath)
            Integer server = available.ceiling(i % k);
            if (server == null) {
                server = available.first();
            }

            // 4. Server assign karein, count badhayein aur busy queue mein daalein
            available.remove(server);
            busy.offer(new int[]{endTime, server});
            count[server]++;
            maxRequests = Math.max(maxRequests, count[server]);
        }

        // 5. Sabse zyada requests handle karne wale saare servers ki list banayein
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            if (count[i] == maxRequests) {
                result.add(i);
            }
        }

        return result;
    }
}

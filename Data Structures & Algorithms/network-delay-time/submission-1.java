class Solution {

    public int networkDelayTime(int[][] times, int n, int k) {
        List<int[]>[] graph = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int[] time : times) {
            int from = time[0];
            int to = time[1];
            int weight = time[2];
            graph[from].add(new int[]{to, weight});
        }
        
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        minHeap.offer(new int[]{k, 0});
        while (!minHeap.isEmpty()) {
            int[] current = minHeap.poll();
            int to = current[0];
            int distance = current[1];
            // 有多條路可以到達同一個 node 時，在 minHeap 內 node 有多個時，可以把尚未處理並較長 distance 移除
            if (distance > dist[to]) {
                continue;
            }

            for (int[] neighbor : graph[to]) {
                int next = neighbor[0];
                int weight = neighbor[1];
                
                int newDist = distance + weight;
                if (newDist < dist[next]) {
                    dist[next] = newDist;
                    minHeap.offer(new int[]{next, newDist});
                }
            }
        }
        int max = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }
            max = Math.max(max, dist[i]);
        }
        return max;
    }
}

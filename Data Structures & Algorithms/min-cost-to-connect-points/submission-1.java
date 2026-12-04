class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        boolean[] visited = new boolean[n];

        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        minHeap.offer(new int[]{0, 0});

        int result = 0;
        int count = 0;
        while (!minHeap.isEmpty() && count < n) {
            int[] cur = minHeap.poll();
            int cost = cur[0];
            int node = cur[1];

            if (visited[node]) {
                continue;
            }
            visited[node] = true;
            result = result + cost;
            count++;
            for (int next = 0; next < n; next++) {
                if (visited[next]) {
                    continue;
                }
                int distance = Math.abs(points[node][0] - points[next][0]) + Math.abs(points[node][1] - points[next][1]);
                minHeap.offer(new int[]{distance, next});
            }
        }

        return result;
    }
}

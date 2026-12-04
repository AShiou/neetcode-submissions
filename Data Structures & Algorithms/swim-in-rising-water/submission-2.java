class Solution {
    public int swimInWater(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dist = new int[m][n];
        for (int i = 0; i < m; i++) {
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        // {目前所需的最低水位, row, col}
        minHeap.offer(new int[]{grid[0][0], 0, 0});
        dist[0][0] = grid[0][0];

        int[][] directions = {
            {0, 1},
            {0, -1},
            {1, 0},
            {-1, 0}
        };
        while (!minHeap.isEmpty()) {
            int[] curr = minHeap.poll();
            int time = curr[0];
            int r = curr[1];
            int c = curr[2];
            if (time > dist[r][c]) {
                continue;
            }
            if (r == m - 1 && c == n - 1) {
                return time;
            }
            for (int[] dir : directions) {
                int nr = r + dir[0];
                int nc = c + dir[1];
                if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                    continue;
                }
                int nextTime = Math.max(time, grid[nr][nc]);

                if (nextTime < dist[nr][nc]) {
                    dist[nr][nc] = nextTime;
                    minHeap.offer(new int[]{nextTime, nr, nc});
                }
            }
        }
        return -1;
    }
}

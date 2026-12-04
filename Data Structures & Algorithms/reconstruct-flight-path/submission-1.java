class Solution {
    private Map<String, PriorityQueue<String>> graph = new HashMap<>();
    private List<String> result = new ArrayList<>();

    public List<String> findItinerary(List<List<String>> tickets) {
        for (List<String> ticket : tickets) {
            String from = ticket.get(0);
            String to = ticket.get(1);

            if (!graph.containsKey(from)) {
                graph.put(from, new PriorityQueue<>());
            }
            graph.get(from).offer(to);
        }

        dfs("JFK");

        Collections.reverse(result);

        return result;
    }

    private void dfs(String start) {
        PriorityQueue<String> dst = graph.get(start);
        while (dst != null && !dst.isEmpty()) {
            String next = dst.poll();
            dfs(next);
        }
        result.add(start);
    }
}

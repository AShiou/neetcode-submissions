class CountSquares {

    private Map<Integer, Map<Integer, Integer>> map;

    public CountSquares() {
        map = new HashMap<>();
    }
    
    public void add(int[] point) {
        int x = point[0];
        int y = point[1];

        map.putIfAbsent(x, new HashMap<>());
        Map<Integer, Integer> ys = map.get(x);
        ys.put(y, ys.getOrDefault(y, 0) + 1);
    }
    
    public int count(int[] point) {
        int x = point[0];
        int y = point[1];

        if (!map.containsKey(x)) {
            return 0;
        }

        int result = 0;
        for (Map.Entry<Integer, Integer> entry : map.get(x).entrySet()) {
            int y1 = entry.getKey();
            int count1 = entry.getValue();

            if (y1 == y) {
                continue;
            }

            int d = Math.abs(y1 - y);
            result += count1 * getCount(x + d, y) * getCount(x + d, y1);
            result += count1 * getCount(x - d, y) * getCount(x - d, y1);
        }
        return result;
    }

    private int getCount(int x, int y) {
        if (!map.containsKey(x)) {
            return 0;
        }
        return map.get(x).getOrDefault(y, 0);
    }
}

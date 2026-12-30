class CountSquares {
    // Stores the frequency of each (x, y) coordinate
    private Map<Integer, Map<Integer, Integer>> pointCounts;
    // Stores all added points for quick iteration
    private List<int[]> points;

    public CountSquares() {
        pointCounts = new HashMap<>();
        points = new ArrayList<>();
    }
    
    public void add(int[] point) {
        int x = point[0];
        int y = point[1];
        
        pointCounts.putIfAbsent(x, new HashMap<>());
        pointCounts.get(x).put(y, pointCounts.get(x).getOrDefault(y, 0) + 1);
        
        points.add(point);
    }
    
    public int count(int[] point) {
        int px = point[0];
        int py = point[1];
        int totalSquares = 0;

        // Treat each existing point (x, y) as the diagonal corner opposite to (px, py)
        for (int[] p : points) {
            int x = p[0];
            int y = p[1];

            // Must have positive area (x != px) and equal side lengths (|px - x| == |py - y|)
            if (x == px || Math.abs(px - x) != Math.abs(py - y)) {
                continue;
            }

            // Check the frequencies of the other two required corners: (px, y) and (x, py)
            int count1 = getCount(px, y);
            int count2 = getCount(x, py);

            totalSquares += count1 * count2;
        }

        return totalSquares;
    }

    private int getCount(int x, int y) {
        if (!pointCounts.containsKey(x)) {
            return 0;
        }
        return pointCounts.get(x).getOrDefault(y, 0);
    }
}

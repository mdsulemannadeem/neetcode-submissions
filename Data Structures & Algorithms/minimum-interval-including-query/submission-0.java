class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        int n = intervals.length;
        int m = queries.length;
        
        // 1. Sort intervals by start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        
        // 2. Store queries with their original indices and sort by query value
        int[][] sortedQueries = new int[m][2];
        for (int i = 0; i < m; i++) {
            sortedQueries[i][0] = queries[i];
            sortedQueries[i][1] = i;
        }
        Arrays.sort(sortedQueries, (a, b) -> Integer.compare(a[0], b[0]));
        
        // Min-Heap storing [interval size, end time], ordered by smallest size
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        
        int[] result = new int[m];
        int i = 0; // Pointer for intervals
        
        // 3. Process each query in ascending order
        for (int[] query : sortedQueries) {
            int qVal = query[0];
            int originalIdx = query[1];
            
            // Add all intervals that start on or before the current query
            while (i < n && intervals[i][0] <= qVal) {
                int start = intervals[i][0];
                int end = intervals[i][1];
                minHeap.offer(new int[]{end - start + 1, end});
                i++;
            }
            
            // Remove intervals from the top that have already ended before the current query
            while (!minHeap.isEmpty() && minHeap.peek()[1] < qVal) {
                minHeap.poll();
            }
            
            // The top of the heap is the smallest valid interval
            result[originalIdx] = minHeap.isEmpty() ? -1 : minHeap.peek()[0];
        }
        
        return result;
    }
}

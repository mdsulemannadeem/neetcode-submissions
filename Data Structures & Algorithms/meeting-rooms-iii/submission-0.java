class Solution {
    public int mostBooked(int n, int[][] meetings) {
        // 1. Sort meetings by start time
        Arrays.sort(meetings, (a, b) -> Integer.compare(a[0], b[0]));

        // 2. Track available rooms (ordered by smallest room index)
        PriorityQueue<Integer> unusedRooms = new PriorityQueue<>();
        for (int i = 0; i < n; i++) {
            unusedRooms.offer(i);
        }

        // 3. Track busy rooms: long[] {endTime, roomNumber}
        // Ordered by earliest endTime, then smallest roomNumber
        PriorityQueue<long[]> usedRooms = new PriorityQueue<>((a, b) -> 
            a[0] != b[0] ? Long.compare(a[0], b[0]) : Long.compare(a[1], b[1])
        );

        int[] count = new int[n];

        for (int[] meeting : meetings) {
            int start = meeting[0];
            int end = meeting[1];
            long duration = end - start;

            // Free up all rooms that have finished by the current meeting's start time
            while (!usedRooms.isEmpty() && usedRooms.peek()[0] <= start) {
                int room = (int) usedRooms.poll()[1];
                unusedRooms.offer(room);
            }

            if (!unusedRooms.isEmpty()) {
                // Case 1: A room is free right now
                int room = unusedRooms.poll();
                usedRooms.offer(new long[]{end, room});
                count[room]++;
            } else {
                // Case 2: All rooms are full; delay the meeting until the earliest room frees up
                long[] earliest = usedRooms.poll();
                long newEndTime = earliest[0] + duration;
                int room = (int) earliest[1];
                
                usedRooms.offer(new long[]{newEndTime, room});
                count[room]++;
            }
        }

        // 4. Find the room with the maximum bookings (tie-broken by smallest index)
        int maxRoom = 0;
        for (int i = 1; i < n; i++) {
            if (count[i] > count[maxRoom]) {
                maxRoom = i;
            }
        }

        return maxRoom;
    }
}

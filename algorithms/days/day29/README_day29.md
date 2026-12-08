# Day 29 - Priority Queue and Meeting Rooms II

## LeetCode 253 - Meeting Rooms II

**Difficulty:** Medium  
**Pattern:** Sorting, Min Heap, Greedy

Given meeting intervals `[start, end]`, return the minimum number of rooms required to hold all meetings. A room can be reused when the next meeting starts at or after the previous meeting ends.

## Implementation

```java
public static int minMeetingRooms(int[][] intervals) {
    Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
    Queue<Integer> priorityQueue = new PriorityQueue<>();

    for (int[] interval : intervals) {
        if (!priorityQueue.isEmpty()
                && interval[0] >= priorityQueue.peek()) {
            priorityQueue.poll();
        }
        priorityQueue.offer(interval[1]);
    }

    return priorityQueue.size();
}
```

## Key idea

Each heap entry represents the end time of the last meeting assigned to an allocated room, including rooms that are already free. The minimum identifies the earliest available room. If the current start is at least that minimum, reuse the room by removing its old end time. Otherwise allocate a new room. Always insert the current end time.

The heap size never decreases after a complete iteration, so its final size is the number of allocated rooms. No separate maximum counter is necessary. This differs from an active-meetings heap that removes all expired meetings and tracks a maximum size.

## Why sort by start time?

Meetings must be assigned in chronological order of their starts. When no room is available, every allocated room has a previously assigned meeting that started no later than the current meeting and ends after its start. All those meetings overlap the current start, so an additional room is unavoidable. When a room is available, reusing it is safe. This proves optimality.

### Counterexample: sorting by end time

Input: `[[1,4], [2,5], [5,6], [4,7]]`

| Meeting (end order) | Heap values after processing |
|---|---|
| [1,4] | [4] |
| [2,5] | [4,5] |
| [5,6] | [5,6] |
| [4,7] | [5,6,7] |

The incorrect result is 3. The meeting starting at 5 was assigned before the meeting starting at 4, leading to an unnecessary room.

| Meeting (start order) | Heap values after processing |
|---|---|
| [1,4] | [4] |
| [2,5] | [4,5] |
| [4,7] | [5,7] |
| [5,6] | [6,7] |

The correct result is 2. Room 1 holds [1,4] and [4,7]; room 2 holds [2,5] and [5,6]. Heap values are displayed in sorted order for readability, not as the internal array layout.

## Comparison with previous interval problems

| Problem | Goal | Sorting key |
|---|---|---|
| Non-overlapping Intervals | Maximize retained meetings | End |
| Meeting Rooms I | Detect any overlap | Start or end |
| Meeting Rooms II | Allocate the minimum number of rooms using this heap algorithm | Start |

## PriorityQueue operations

- `peek()`: O(1), inspect the minimum.
- `poll()`: O(log n), remove the minimum.
- `offer()`: O(log n) amortized, insert an element.
- `size()`: O(1), return the number of entries.

## Complexity

- Time: O(n log n), including sorting and heap operations.
- Auxiliary space: O(n), including the heap and Java object-array sorting workspace.
- Sorting changes the order of the input array.

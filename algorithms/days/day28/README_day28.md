# Day 28 - Greedy and Intervals

## 1. Non-overlapping Intervals (LeetCode 435)

**Difficulty:** Medium  
**Pattern:** Greedy + Sorting

### Problem

Return the minimum number of intervals that must be removed so that the remaining intervals do not overlap. Touching endpoints are allowed.

### Approach

Sort intervals by their ending time. Always retain the earliest-finishing compatible interval, leaving as much room as possible for future intervals. The criterion is the ending time, not the interval length.

Track `lastEnd`, the end of the last retained interval. If the current start is smaller than `lastEnd`, increment `removed` without changing `lastEnd`. Otherwise, retain the interval and update `lastEnd`.

Initializing `lastEnd` to `Integer.MIN_VALUE` allows the first interval to be processed by the same loop, including intervals with negative endpoints.

```java
public static int eraseOverlapIntervals(int[][] intervals) {
    Arrays.sort(intervals, Comparator.comparingInt(a -> a[1]));

    int removed = 0;
    int lastEnd = Integer.MIN_VALUE;

    for (int[] interval : intervals) {
        if (interval[0] < lastEnd) {
            removed++;
        } else {
            lastEnd = interval[1];
        }
    }

    return removed;
}
```

### Why the greedy choice is optimal

In an optimal schedule, the first selected interval can be replaced by the earliest-finishing interval without invalidating any subsequent interval. Repeating this argument for the remaining compatible intervals proves that the greedy strategy maximizes the number of retained intervals and therefore minimizes removals.

## 2. Meeting Rooms I (LeetCode 252)

**Difficulty:** Easy  
**Pattern:** Sorting + Intervals

### Problem

Determine whether a person can attend every meeting without any overlap. Return a boolean.

### Approach

Reuse the end-time sorting strategy from the previous problem. Instead of counting overlapping intervals, immediately return `false` when an overlap is detected. If the entire scan completes, return `true`.

The initial value `lastEnd = 0` is valid because meeting start times are non-negative. An empty input returns `true`.

```java
public static boolean canAttendMeetings(int[][] intervals) {
    Arrays.sort(intervals, Comparator.comparingInt(i -> i[1]));

    int lastEnd = 0;

    for (int[] interval : intervals) {
        if (interval[0] < lastEnd) {
            return false;
        } else {
            lastEnd = interval[1];
        }
    }

    return true;
}
```

Sorting by start time is also valid for this problem. Sorting by end time works because a later-ending interval that starts before the previous interval ends necessarily overlaps it.

## Complexity

| Problem | Time | Auxiliary space (excluding sorting) |
| --- | --- | --- |
| Non-overlapping Intervals | O(n log n) | O(1) |
| Meeting Rooms I | O(n log n) | O(1) |

Java's comparator-based object-array sorting can require O(n) auxiliary space in the worst case. Both implementations reorder the input array in place.

## Key takeaways

- Earliest finishing time is the greedy selection criterion for maximizing compatible intervals.
- Touching endpoints are compatible: `start >= lastEnd`.
- Update `lastEnd` only when an interval is retained.
- `Comparator.comparingInt` creates a comparator from an integer key extractor.
- The same interval scan can solve different problems by changing the action taken when an overlap occurs.

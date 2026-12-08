# Day 27 - Insert Interval

## LeetCode 57 - Insert Interval

- Difficulty: Medium
- Topic: Intervals
- Approach: Linear Scan (Three Phases)

## Problem

Insert a new interval into a sorted array of non-overlapping intervals. Merge overlapping intervals and return a sorted, non-overlapping result. Intervals sharing an endpoint overlap.

## Approach

1. **Before:** Add intervals whose end is strictly smaller than the new interval's start.
2. **Merge:** While the current interval starts at or before the merged interval's end, update the boundaries using `Math.min` and `Math.max`.
3. **After:** Add the merged interval, then append all remaining intervals unchanged.

## Implementation

```java
public static int[][] insert(int[][] intervals, int[] newInterval) {
    List<int[]> result = new ArrayList<>();
    int i = 0;

    // Before
    while (i < intervals.length && intervals[i][1] < newInterval[0]) {
        result.add(intervals[i]);
        i++;
    }

    // Merge
    int start = newInterval[0];
    int end = newInterval[1];

    while (i < intervals.length && end >= intervals[i][0]) {
        start = Math.min(start, intervals[i][0]);
        end = Math.max(end, intervals[i][1]);
        i++;
    }

    result.add(new int[]{start, end});

    // After
    while (i < intervals.length) {
        result.add(intervals[i]);
        i++;
    }

    return result.toArray(int[][]::new);
}
```

## Key Insights

Two closed intervals overlap when both `currentEnd >= start` and `currentStart <= end` hold. The first phase eliminates all intervals completely to the left. Because the input is sorted and non-overlapping, the second phase only needs to check `currentStart <= end`.

The merged start can decrease only during the first merge because subsequent intervals have larger starting values. The merged end can increase multiple times. Using the updated `end` keeps the merge condition consistent with the current merged interval.

## Example

Input: `[[1,2], [3,5], [6,10], [12,15]]`, new interval `[4,8]`.

| Phase | Current interval | Action |
| --- | --- | --- |
| Before | [1,2] | Append unchanged |
| Merge | [3,5] | Expand to [3,8] |
| Merge | [6,10] | Expand to [3,10] |
| Merge | [12,15] | Stop merging |
| After | [12,15] | Append after [3,10] |

Output: `[[1,2], [3,10], [12,15]]`.

## Complexity

- Time: O(n), since the three loops share one advancing index and conversion to an array is linear.
- Space: O(n), including the result list and returned array. Scalar working state is O(1).
- No additional sorting is required.

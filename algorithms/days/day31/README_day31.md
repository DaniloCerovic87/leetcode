# Day 31 - Merge K Sorted Arrays

## Problem

Merge `k` arrays sorted in non-decreasing order into one sorted array. Preserve duplicates and support empty arrays and arrays of different lengths.

Example: `[[1,4,7],[2,5,8],[3,6,9]]` produces `[1,2,3,4,5,6,7,8,9]`.

## Approach: K-way Merge with a Min Heap

The initial idea was to insert all N elements into a Min Heap and poll them into the result. This works, but requires O(N log N) time and O(N) auxiliary space.

Because each input array is sorted, only its first unprocessed element needs to be considered. The heap stores pairs `[arrayIndex, elementIndex]`, compared by their actual values in the input arrays.

1. Calculate the total output length and insert the first element of each non-empty array.
2. Allocate the result array.
3. Poll the smallest candidate and append its value to the result.
4. Insert the next element from the same array if it exists.
5. Repeat until the heap is empty.

## Java implementation

```java
public static int[] mergeKSortedArrays(int[][] arrays) {
    Queue<int[]> queue = new PriorityQueue<>(
            Comparator.comparingInt(a -> arrays[a[0]][a[1]])
    );

    int totalLength = 0;

    for (int i = 0; i < arrays.length; i++) {
        int length = arrays[i].length;
        if (length == 0) {
            continue;
        }
        totalLength += length;
        queue.offer(new int[]{i, 0});
    }

    int[] result = new int[totalLength];
    int index = 0;

    while (!queue.isEmpty()) {
        int[] current = queue.poll();
        result[index] = arrays[current[0]][current[1]];
        index++;

        if (current[1] + 1 < arrays[current[0]].length) {
            queue.offer(new int[]{current[0], current[1] + 1});
        }
    }

    return result;
}
```

## Walkthrough

Heap contents below are shown in sorted order for readability; the heap itself is not fully sorted.

| Polled | Next candidate | Heap after replacement | Result |
|---|---|---|---|
| - | - | 1, 2, 3 | [] |
| 1 | 4 | 2, 3, 4 | [1] |
| 2 | 5 | 3, 4, 5 | [1,2] |
| 3 | 6 | 4, 5, 6 | [1,2,3] |
| 4 | 7 | 5, 6, 7 | [1,2,3,4] |
| 5 | 8 | 6, 7, 8 | [1,2,3,4,5] |
| 6 | 9 | 7, 8, 9 | [1,2,3,4,5,6] |
| 7 | - | 8, 9 | [1,2,3,4,5,6,7] |
| 8 | - | 9 | [1,2,3,4,5,6,7,8] |
| 9 | - | empty | [1,2,3,4,5,6,7,8,9] |

## Correctness and invariant

At the beginning of each iteration, the heap contains exactly one first unprocessed element from each non-exhausted array. All later elements of that array are greater than or equal to its candidate. Therefore, the smallest heap candidate is also the global minimum among all remaining elements.

Polling it and inserting its successor preserves the invariant. Every element is emitted exactly once, so the output is sorted and preserves duplicates.

## Complexity

Let N be the total number of elements and k the number of arrays.

- Time: O(k + N log(k + 1)), including scanning empty arrays. For non-empty arrays and k >= 2, this simplifies to O(N log k).
- Auxiliary space: O(k), excluding the O(N) output array.
- Each element is offered and polled exactly once.
- The heap contains at most k elements at any time.

For 100 arrays with 1,000 elements each, there are 100,000 offers and 100,000 polls, but at most 100 simultaneous heap entries. Sorted input reduces the cost of each heap operation, not the number of elements processed.

## Improvements made

- Compare actual values rather than element indices.
- Skip empty arrays and check successor bounds.
- Preallocate the primitive output array instead of using an ArrayList and converting it through streams. This eliminates O(N) auxiliary result storage and boxing.
- Input arrays are not modified.

## Key takeaway

Exploit existing sorted order by keeping only one candidate per input array. A smaller heap makes each operation cheaper while preserving the global ordering guarantee.

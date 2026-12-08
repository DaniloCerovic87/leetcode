# Day 30 - Kth Largest Element in an Array

## Problem

- LeetCode: [215. Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/)
- Difficulty: Medium
- Pattern: Priority Queue / Bounded Min Heap

Given an integer array `nums` and an integer `k`, return the kth largest element without sorting the entire array. Duplicate values count as separate elements.

## Solution

```java
public static int findKthLargest(int[] nums, int k) {
    Queue<Integer> priorityQueue = new PriorityQueue<>();

    for (int n : nums) {
        priorityQueue.offer(n);
        if (priorityQueue.size() > k) {
            priorityQueue.poll();
        }
    }

    return priorityQueue.poll();
}
```

Java's `PriorityQueue` uses a Min Heap by default. Insert each element and remove the smallest whenever the heap exceeds `k` elements. After processing the array, the heap contains the `k` largest elements, including duplicates. Its root is therefore the kth largest element.

The original solution uses `poll()` to return the result. `peek()` is preferable because it returns the same value in O(1) time without removing it.

## Example

Input: `nums = [3, 2, 1, 5, 6, 4]`, `k = 2`.

| Element | After insertion | After size adjustment |
|---|---|---|
| 3 | [3] | [3] |
| 2 | [2, 3] | [2, 3] |
| 1 | [1, 2, 3] | [2, 3] |
| 5 | [2, 3, 5] | [3, 5] |
| 6 | [3, 5, 6] | [5, 6] |
| 4 | [4, 5, 6] | [5, 6] |

Heap values are displayed in sorted order for readability; the internal heap is not necessarily sorted.

Result: `5`.

## Correctness invariant

After processing `i` elements, the heap contains the largest `min(i, k)` elements seen so far. Inserting the next element introduces one new candidate. If the size exceeds `k`, removing the minimum discards exactly one candidate that is not needed among the largest `k`. The invariant is preserved. Once all elements have been processed, the minimum of the retained elements is the kth largest overall.

## Complexity

- Time: O(n log k) for k >= 2; O(n) for k = 1. Equivalently, O(n log(k + 1)).
- Auxiliary space: O(k). The heap temporarily contains at most k + 1 elements.
- `offer()` and `poll()`: O(log(k + 1)), with insertion amortized when resizing is considered.
- `peek()` and `size()`: O(1).
- The input array is not modified.

## Optional optimization

When the heap already contains `k` elements, a new value less than or equal to its root can be skipped. Otherwise, replace the root with the new value. This reduces unnecessary heap operations without changing worst-case asymptotic complexity.

## Testing

The exercise includes 15 test cases covering duplicates, negative numbers, sorted inputs, boundary values, k = 1, k = n, and maximum input size.

The expected value in the original maximum-size test was incorrect. For the following input, the correct tenth largest element is 9998:

```java
int[] largeInput = new int[100000];
for (int i = 0; i < largeInput.length; i++) {
    largeInput[i] = i % 20001 - 10000;
}
test(largeInput, 10, 9998);
```

The values 10000, 9999 and 9998 each occur four times. Thus, positions 9 through 12 in descending order contain 9998.

## Key takeaways

- A Priority Queue defines priority-based access; a heap is one way to implement it.
- A Min Heap efficiently removes the smallest candidate while retaining the largest k elements.
- `new PriorityQueue<>(k)` specifies initial capacity, not a maximum size.
- A bounded heap is useful for top-k problems and streaming data.
- Use `peek()` when only the root value is needed.

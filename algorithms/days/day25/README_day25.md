# Day 25 - Two Pointers: 3Sum

## Problem

[LeetCode 15 - 3Sum](https://leetcode.com/problems/3sum/)

Find all unique triplets in an integer array whose sum is zero. Each triplet must use three distinct indices.

## Approach

1. Sort the array.
2. Fix one element at index `i` and skip repeated fixed values.
3. Use two pointers, `left = i + 1` and `right = nums.length - 1`, to search the remaining suffix.
4. If the sum is negative, move `left` forward. If it is positive, move `right` backward.
5. If the sum is zero, add the triplet, move both pointers, and skip repeated values while `left < right`.

## Handling Duplicates

- Skip duplicate fixed elements to avoid repeating an entire search for the same value.
- After finding a valid triplet, skip duplicate left and right values to avoid returning the same triplet within a single search.
- Always check `left < right` before accessing elements in the duplicate-skipping loops.

## Complexity

- **Time:** O(n²) — sorting is dominated by the outer loop and the linear two-pointer search for each fixed element.
- **Auxiliary space:** O(1) for the two-pointer search, excluding sorting overhead and the result list.

The algorithm sorts the input array in place.

## Key Takeaways

- Reduce 3Sum to repeated Two Sum II searches on a sorted array.
- Understand the difference between skipping duplicate fixed elements and skipping duplicate pointer values.
- Move both pointers after finding a valid triplet before checking for duplicates.
- Maintain valid pointer boundaries throughout nested loops.

# Day 23 – Binary Search Review and Two Pointers

## Binary Search Review

Reviewed the following concepts:

- Exact search and loop boundaries (`left <= right` vs. `left < right`).
- Lower Bound, Upper Bound, first and last occurrence, floor and ceil.
- Searching rotated sorted arrays, including duplicates.
- Binary Search on Answer, monotonic predicates and search boundaries.
- Koko Eating Bananas and Capacity to Ship Packages Within D Days.

## LeetCode 167 – Two Sum II: Input Array Is Sorted

**Difficulty:** Medium

Given a sorted array, find two distinct elements whose sum equals the target. Return their 1-based indices using constant extra space.

### Approach: Two Pointers

Initialize `left` at the beginning and `right` at the end of the array.

- If the sum equals the target, return both indices incremented by one.
- If the sum is greater than the target, decrement `right`.
- If the sum is smaller than the target, increment `left`.

Because the array is sorted, each pointer movement safely eliminates an element that cannot form a valid pair with any remaining candidate. Duplicate values may cause the sum to remain unchanged after a pointer movement.

### Java Solution

```java
public static int[] twoSum(int[] numbers, int target) {
    int left = 0;
    int right = numbers.length - 1;

    while (left < right) {
        int currentValue = numbers[left] + numbers[right];
        if (currentValue == target) {
            return new int[]{left + 1, right + 1};
        } else if (currentValue > target) {
            right--;
        } else {
            left++;
        }
    }

    return new int[]{};
}
```

### Complexity

- Time: **O(n)**
- Auxiliary space: **O(1)**

## Key Takeaways

- Two Pointers does not always require a sorted array; this particular approach does.
- Pointer movement must safely eliminate impossible candidates, not merely change the current sum.
- `left < right` ensures that two distinct elements are considered. The original `left != right` condition also works here because only one pointer moves by one position per iteration.
- Tests for this problem must respect the guarantee of exactly one valid solution.

## Next Steps

- LeetCode 11 – Container With Most Water.
- Revisit Binary Search on Answer later with a new problem.

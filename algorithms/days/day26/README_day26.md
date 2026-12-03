# Day 26 - Two Pointers: Read & Write

## LeetCode 80 - Remove Duplicates from Sorted Array II

**Difficulty:** Medium

### Problem

Given a sorted integer array, remove extra duplicates in-place so that each value appears at most twice. Return the number of retained elements, preserving their relative order.

**Example:**

- Input: `[1, 1, 1, 2, 2, 3]`
- Output: `k = 5`, valid prefix: `[1, 1, 2, 2, 3]`

### Approach

The initial solution used read and write pointers together with a duplicate counter. The refined solution eliminates the counter by inspecting the already processed prefix.

- `read` scans the input array.
- `write` identifies the next available position in the result.
- Accept the current element if fewer than two elements have been retained or if it differs from the second-to-last retained element.
- Increment `write` only when an element is accepted.

### Java Solution

```java
public static int removeDuplicates(int[] nums) {
    int write = 0;

    for (int read = 0; read < nums.length; read++) {
        if (write < 2 || nums[read] != nums[write - 2]) {
            nums[write] = nums[read];
            write++;
        }
    }

    return write;
}
```

### Invariant and Correctness

Before each iteration, the prefix `nums[0..write-1]` contains the valid result for the processed input, with at most two occurrences of each value.

Because the array is sorted, if the current value equals `nums[write - 2]`, the last two retained elements must both equal that value. Accepting it would create a third occurrence.

The short-circuit evaluation of `||` prevents access to a negative index when `write < 2`. Since `write <= read`, writing never overwrites unread elements.

### Complexity

- **Time:** O(n) — a single traversal.
- **Auxiliary space:** O(1) — only two pointers are needed.

### Generalization

To allow at most `k` occurrences of each value, for `k >= 1`, use:

```java
if (write < k || nums[read] != nums[write - k]) {
    nums[write++] = nums[read];
}
```

### Testing

The exercise includes 15 test cases covering single elements, repeated values, arrays without duplicates, negative numbers, boundary values, and maximum input length. The implementation was reviewed logically; test execution was not verified.

### Key Takeaways

- Read and write pointers can move in the same direction at different speeds.
- The processed prefix can replace an explicit duplicate counter.
- Sorted order enables efficient duplicate detection.
- The same pattern generalizes to any positive maximum occurrence count.

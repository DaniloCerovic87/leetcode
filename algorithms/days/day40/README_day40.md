# Day 40 – Sum Root to Leaf Numbers

## LeetCode 129 — Medium

**Topics:** Binary Tree, DFS, Recursion, Preorder Traversal

## Problem

Given a binary tree containing digits from 0 to 9, return the sum of all numbers represented by root-to-leaf paths. A leaf has no children. The tree contains 1–1000 nodes, its depth does not exceed 10, and the answer fits in a signed 32-bit integer.

## Example

```text
        4
       / \
      9   0
     / \
    5   1
```

The numbers are 495, 491 and 40. Their sum is **1026**.

## Approach

Use DFS to build each number incrementally, without knowing the path length in advance:

```java
currentValue = currentValue * 10 + node.val;
```

For each recursive call:

1. Return zero for a null node.
2. Append the current digit to the accumulated number.
3. Return the completed number if the current node is a leaf.
4. Otherwise, return the sum of the results from both subtrees.

The accumulated number travels top-down, while the sums travel bottom-up. Java passes the primitive `int` by value, so the branches maintain independent path values.

## Final solution

```java
public static int sumNumbers(TreeNode root) {
    return dfsPreOrder(root, 0);
}

private static int dfsPreOrder(TreeNode node, int currentValue) {
    if (node == null) {
        return 0;
    }

    currentValue = currentValue * 10 + node.val;

    if (node.left == null && node.right == null) {
        return currentValue;
    }

    int leftSum = dfsPreOrder(node.left, currentValue);
    int rightSum = dfsPreOrder(node.right, currentValue);

    return leftSum + rightSum;
}
```

## Refactoring

The initial solution used an `int[] sum` accumulator shared by recursive calls. It was correct, but returning subtree sums removes mutable shared state. The private helper remains useful because it accepts an additional parameter, `currentValue`, which is not part of the public API.

## Complexity

- Time: O(n), because every node is visited once.
- Auxiliary space: O(h), where h is the tree height, due to the recursive call stack.
- Balanced tree: O(log n) auxiliary space.
- Skewed tree: O(n) auxiliary space in general. For this problem, depth is bounded by 10.

## Key takeaways

- Append a digit arithmetically instead of using strings or calculating powers of ten in advance.
- Distinguish a null branch from a leaf.
- Combine top-down path state with bottom-up aggregation.
- Prefer returning results when shared mutable state is unnecessary.
- Keep a helper method when recursion requires additional parameters.

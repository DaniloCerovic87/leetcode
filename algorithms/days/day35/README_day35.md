# Day 35 - Path Sum

## LeetCode 112 - Path Sum (Easy)

Given the root of a binary tree and an integer `targetSum`, return `true` if there is a root-to-leaf path whose node values add up to `targetSum`.

A leaf is a node with no children. An empty tree returns `false`.

## Approach - Preorder DFS

1. Start with a running sum of zero.
2. Return `false` if the current node is null.
3. Add the current node's value to the running sum.
4. Return `true` if the node is a leaf and the sum equals the target.
5. Recursively search the left and right subtrees using short-circuit evaluation.

## Java Solution

```java
public static boolean hasPathSum(TreeNode root, int targetSum) {
    return dfsPreorder(root, 0, targetSum);
}

private static boolean dfsPreorder(TreeNode treeNode, int currentSum, int targetSum) {
    if (treeNode == null) {
        return false;
    }

    currentSum += treeNode.val;

    if (currentSum == targetSum && treeNode.left == null && treeNode.right == null) {
        return true;
    }

    return dfsPreorder(treeNode.left, currentSum, targetSum)
            || dfsPreorder(treeNode.right, currentSum, targetSum);
}
```

## Key Learning - Global State vs. Path State

The initial implementation used a shared `int[] currentSum`. This caused values accumulated in the left subtree to incorrectly affect the sum in the right subtree.

Consider the following tree with `targetSum = 4`:

```text
    1
   / \
  2   3
```

With shared mutable state, the sum becomes 1, then 3, and finally 6. The correct sum for the right path is 4.

Passing a primitive `int` solves this problem because Java passes arguments by value. Each recursive call receives its own copy of the running sum. Changes in one branch do not affect another branch.

| Problem | State | Representation |
| --- | --- | --- |
| Diameter of Binary Tree | Global maximum | `int[] maxDiameter` |
| Balanced Binary Tree | Global balance flag | `boolean[] result` |
| Path Sum | Current path sum | `int currentSum` |

Backtracking with shared mutable state is also possible, but passing a primitive is simpler here.

## Short-Circuit Evaluation

The `||` operator evaluates the right recursive call only if the left call returns `false`. This allows the search to terminate early when a valid path is found.

## Complexity Analysis

- **Time:** O(n) in the worst case, because every node may need to be visited.
- **Auxiliary space:** O(h), where h is the height of the tree, due to the recursion stack.
- **Balanced tree:** O(log n) auxiliary space.
- **Completely skewed tree:** O(n) auxiliary space.

Each stack frame requires constant space. Passing the running sum by value does not change the asymptotic space complexity.

## Edge Cases

- Empty tree.
- Single node matching or not matching the target.
- Matching sum at an internal node rather than a leaf.
- Negative and zero values.
- A valid path in either subtree.
- No valid root-to-leaf path.

## Summary

- Practiced preorder DFS and root-to-leaf path traversal.
- Learned to distinguish global state from path-specific state.
- Corrected a shared mutable state bug using primitive parameters.
- Applied short-circuit evaluation and analyzed time and space complexity.

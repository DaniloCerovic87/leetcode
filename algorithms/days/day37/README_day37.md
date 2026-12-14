# Day 37 - Binary Tree Maximum Path Sum

## Problem

**LeetCode 124 - Binary Tree Maximum Path Sum (Hard)**

Given a non-empty binary tree, find the maximum sum of any non-empty path. A path follows connected edges, cannot visit a node twice, and does not need to pass through the root.

Constraints: 1–30,000 nodes; node values between -1000 and 1000.

## Phase 1 - Positive Values Only

We first solved a simplified version containing strictly positive values, using `BinaryTreeMaximumPathSumPositive`.

The key insight is that a postorder DFS computes two different quantities:

- The best path passing through the current node, potentially using both child branches.
- The best downward path starting at the current node, using at most one child branch, which can be extended by its parent.

```java
public static int maxPathSum(TreeNode root) {
    int[] max = new int[]{0};
    dfsPostOrder(root, max);
    return max[0];
}

private static int dfsPostOrder(TreeNode node, int[] max) {
    if (node == null) {
        return 0;
    }

    int left = dfsPostOrder(node.left, max);
    int right = dfsPostOrder(node.right, max);

    max[0] = Math.max(max[0], left + right + node.val);

    return Math.max(left, right) + node.val;
}
```

For example:

```text
       1
      / \
     5   2
    / \
   10  20
```

At node 5, the candidate is 35, but the returned gain is 25. At the root, the candidate is 28. The global maximum remains 35, demonstrating why the answer need not include the root.

## Phase 2 - Original Problem

Two changes extend the positive-only solution to arbitrary integer values:

1. Ignore negative branch contributions using `Math.max(0, gain)`.
2. Initialize the global maximum to `Integer.MIN_VALUE` so that all-negative trees are handled correctly.

### Final Java Solution

Class: `BinaryTreeMaximumPathSum` (`days.day37`).

```java
public static int maxPathSum(TreeNode root) {
    int[] max = new int[]{Integer.MIN_VALUE};
    dfsPostOrder(root, max);
    return max[0];
}

private static int dfsPostOrder(TreeNode node, int[] max) {
    if (node == null) {
        return 0;
    }

    int left = Math.max(0, dfsPostOrder(node.left, max));
    int right = Math.max(0, dfsPostOrder(node.right, max));

    max[0] = Math.max(max[0], left + right + node.val);

    return Math.max(left, right) + node.val;
}
```

### Why It Works

Every non-empty path has a unique highest node. At that node, the path consists of the node itself and up to two downward branches. Postorder DFS computes the best extendable gain from each child before evaluating the current node. Negative gains can be omitted, and the current node is always included in its candidate. Taking the maximum candidate over all nodes therefore considers an optimal path regardless of where it starts or ends.

The returned gain uses at most one branch because extending a two-branch path through a parent would create a fork rather than a valid path.

### Negative Values Example

```text
       10
      /  \
    -3    5
    / \
   20  1
```

Node -3 returns 17 (20 - 3). Its parent retains that positive contribution. The maximum path is `20 -> -3 -> 10 -> 5`, with sum 32.

We discard negative **branch sums**, not individual negative nodes.

## Complexity

| Metric | Complexity |
|---|---|
| Time | O(n) |
| Auxiliary space | O(h) |
| Balanced tree space | O(log n) |
| Skewed tree space | O(n) |

Each node is processed once with constant work. The shared maximum array occupies O(1) space; the recursive call stack occupies O(h), where h is the tree height. Very deep trees may cause `StackOverflowError` in Java.

## Test Coverage

Both exercise classes were provided with 15 test cases each, covering single nodes, balanced and skewed trees, paths excluding the root, and large complete trees. The original problem additionally covers negative values, zero, all-negative trees, and mixed-sign paths.

Representative expected results:

| Input (level order) | Maximum sum |
|---|---:|
| [5] | 5 |
| [-5] | -5 |
| [0] | 0 |
| [1, 2, 3] | 6 |
| [-10, 9, 20, null, null, 15, 7] | 42 |
| [-5, -2, -3] | -2 |
| [5, -10, 20] | 25 |
| [10, -3, 5, 20, 1] | 32 |
| Complete tree with 30,000 nodes of value 1 | 29 |

The solutions were reviewed logically during the session; automated test execution was not independently verified.

## Key Takeaways

- Postorder DFS supports bottom-up computation.
- A recursive return value does not have to be the final answer.
- The global maximum and the extendable downward gain serve different purposes.
- The approach is closely related to Diameter of Binary Tree, but uses node values rather than edge counts.
- Simplifying a hard problem first can reveal the core algorithm before handling edge cases.

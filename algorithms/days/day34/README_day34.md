# Day 34 - Balanced Binary Tree

## LeetCode 110 - Balanced Binary Tree (Easy)

Given the root of a binary tree, determine whether it is height-balanced. For every node, the heights of its left and right subtrees must differ by at most one. An empty tree is balanced.

### Examples

```text
      3
     / \
    9   20
       /  \
      15   7
```

Output: `true`

```text
      1
     / \
    2   3
   /   / \
  4   6   7
 /
5
```

Output: `false`. Although the root is locally balanced, node 2 has subtree heights 2 and 0.

### Approach: Postorder DFS

The initial solution was developed independently using postorder traversal and a shared one-element boolean array. Each recursive call computes the height of its subtree, while the shared flag records whether an imbalance has been discovered.

1. Return 0 for an empty subtree.
2. Recursively compute the left and right subtree heights.
3. Set the shared flag to false if their absolute difference exceeds 1.
4. Return one plus the larger height to the parent.

### Final solution with early termination

```java
public static boolean isBalanced(TreeNode root) {
    boolean[] result = new boolean[]{true};
    dfsPostOrder(root, result);
    return result[0];
}

private static int dfsPostOrder(TreeNode node, boolean[] result) {
    if (node == null || !result[0]) {
        return 0;
    }

    int left = dfsPostOrder(node.left, result);
    int right = dfsPostOrder(node.right, result);

    if (Math.abs(left - right) > 1) {
        result[0] = false;
    }

    return 1 + Math.max(left, right);
}
```

### Why it works

While the flag remains true, each completed recursive call returns the exact height of its subtree. Postorder traversal ensures that both child heights are available before checking the current node. If any node violates the balance condition, the flag becomes false and never becomes true again. Therefore, the final flag is true exactly when every node satisfies the balance condition.

Once an imbalance is found, subsequent recursive calls return immediately. Returning 0 at that point does not necessarily represent the actual subtree height, but this is safe because the final answer is already false. Existing stack frames unwind normally; no further recursive descent is needed.

The original condition `left > right + 1 || right > left + 1` is equivalent to `Math.abs(left - right) > 1` under the problem constraints. The latter expresses the definition more directly.

### Complexity analysis

| Metric | Complexity |
| --- | --- |
| Worst-case time | O(n) |
| Auxiliary space | O(h) |
| Balanced tree stack space | O(log n) |
| Completely skewed tree stack space | O(n) |
| Shared boolean array | O(1) |

Here, n is the number of nodes and h is the height measured in levels. Each node is processed at most once. A balanced tree requires visiting every node, so early termination does not improve worst-case time complexity. A skewed tree can require descending to its deepest node before detecting an imbalance, so worst-case stack space remains linear.

### Test coverage

| # | Test case | Expected |
| --- | --- | --- |
| 1 | Empty tree | true |
| 2 | Single node | true |
| 3 | Root with left child | true |
| 4 | Root with right child | true |
| 5 | Root with two children | true |
| 6 | LeetCode balanced example | true |
| 7 | LeetCode unbalanced example | false |
| 8 | Left-skewed tree | false |
| 9 | Right-skewed tree | false |
| 10 | Perfect binary tree | true |
| 11 | Balanced root with an unbalanced subtree | false |
| 12 | Negative and duplicate values | true |
| 13 | Boundary values | true |
| 14 | 200-node skewed tree | false |
| 15 | 5,000-node complete binary tree | true |

Expected results were reviewed logically; the Java test suite was not executed as part of preparing this README.

### Key takeaways

- Postorder DFS is useful when a parent depends on information computed by its children.
- A locally balanced root does not guarantee a balanced tree.
- Recursive return values and shared algorithm state serve different purposes.
- Early termination can avoid unnecessary traversal without changing worst-case asymptotic complexity.
- A one-element array provides shared mutable state without introducing a static field.

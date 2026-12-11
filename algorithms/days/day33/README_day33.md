# Day 33 - Binary Trees: Compute DFS

## Overview

Today we moved from DFS traversal to computing results recursively. Both problems use postorder DFS: child results are computed before processing the current node. Both solutions were derived independently before review.

Each exercise defines its own static nested `TreeNode` class, avoiding dependencies on previous days.

## 1. LeetCode 104 - Maximum Depth of Binary Tree (Easy)

Given the root of a binary tree, return the number of nodes on the longest root-to-leaf path. An empty tree has depth 0.

### Solution

```java
public static int maxDepth(TreeNode root) {
    return dfsPostOrder(root);
}

public static int dfsPostOrder(TreeNode node) {
    if (node == null) {
        return 0;
    }

    int left = dfsPostOrder(node.left);
    int right = dfsPostOrder(node.right);

    return 1 + Math.max(left, right);
}
```

The base case returns zero. Each non-null node contributes one to the greater of its two subtree depths. By induction, the returned value is the maximum depth of the current subtree.

## 2. LeetCode 543 - Diameter of Binary Tree (Easy)

Return the length of the longest path between any two nodes, measured in edges. The path does not necessarily pass through the root.

### Solution

```java
public static int diameterOfBinaryTree(TreeNode root) {
    int[] maxDiameter = new int[]{0};
    dfsPostOrder(root, maxDiameter);
    return maxDiameter[0];
}

private static int dfsPostOrder(TreeNode node, int[] max) {
    if (node == null) {
        return 0;
    }

    int left = dfsPostOrder(node.left, max);
    int right = dfsPostOrder(node.right, max);

    max[0] = Math.max(left + right, max[0]);
    return 1 + Math.max(left, right);
}
```

The original solution included a separate leaf check. It was correct but redundant: a leaf has two zero subtree depths, so the general formula already returns 1 without changing the maximum.

### Two different results

- `left + right` is the longest path through the current node, measured in edges.
- `1 + Math.max(left, right)` is the subtree depth in nodes returned to the parent. A path extended by a parent can use only one downward branch.
- The shared one-element array tracks the maximum candidate across all nodes. Java passes the array reference by value, so all recursive calls can update the same array. A fresh array per invocation avoids shared static state.

Every simple path has a highest node (the lowest common ancestor of its endpoints). The candidate at that node is at least as long as that path, and every candidate represents a valid path. Taking the maximum therefore gives the diameter.

### Example

```text
        1
       / \
      2   3
     / \
    4   5
```

| Node (postorder) | Left depth | Right depth | Running diameter | Returned depth |
|---|---:|---:|---:|---:|
| 4 | 0 | 0 | 0 | 1 |
| 5 | 0 | 0 | 0 | 1 |
| 2 | 1 | 1 | 2 | 2 |
| 3 | 0 | 0 | 2 | 1 |
| 1 | 2 | 1 | 3 | 3 |

Maximum depth: 3 nodes. Diameter: 3 edges (4 -> 2 -> 1 -> 3).

A diameter can also be entirely inside a subtree:

```text
        1
       /
      2
     / \
    3   4
   /     \
  5       6
```

Diameter: 4 edges (5 -> 3 -> 2 -> 4 -> 6).

## Complexity

| Metric | Maximum Depth | Diameter |
|---|---|---|
| Time | O(n) | O(n) |
| Auxiliary space | O(h) | O(h) |
| Balanced tree stack | O(log n) | O(log n) |
| Completely skewed tree stack | O(n) | O(n) |
| Output space | O(1) | O(1) |

Here `n` is the number of nodes and `h` is the height measured in nodes. Each node is visited once. The maximum number of simultaneous recursive frames is proportional to the tree height (plus a constant for null calls). The diameter accumulator uses constant extra space. Very deep skewed trees may exceed the Java call stack.

## Testing

Each exercise has 15 prepared test cases covering single nodes, left/right children, perfect trees, skewed trees, asymmetric trees, negative and duplicate values, zigzag trees, and a complete tree of 10,000 nodes. Maximum Depth also tests an empty tree; Diameter tests a longest path that excludes the root. The large complete tree has depth 14 and diameter 25.

Solutions and expected results were reviewed logically; the Java test suites were not independently executed.

## Key Takeaways

- Postorder DFS is useful when a parent needs results from its children.
- Recursive functions can return computed values instead of merely visiting nodes.
- Distinguish the value returned to a parent from the best result found anywhere in the tree.
- Space complexity measures peak simultaneous memory usage, not the total number of recursive calls.
- Depth in nodes and diameter in edges are different measurements.

# Day 36 - Count Good Nodes in Binary Tree

## LeetCode 1448 (Medium)

Given a binary tree, count the nodes for which no ancestor on the path from the root has a strictly greater value. The root is always a good node, and equal values are allowed.

## Approach - DFS

Use a top-down DFS to carry the maximum value of the current path and a bottom-up return value to aggregate the number of good nodes.

1. Return zero for a null node.
2. Check whether the current node is greater than or equal to the maximum of its ancestors.
3. Update the path maximum before visiting the children.
4. Return the sum of the left and right subtree counts, plus one if the current node is good.

## Java Solution

```java
public static int goodNodes(TreeNode root) {
    return dfsPreOrder(root, Integer.MIN_VALUE);
}

private static int dfsPreOrder(TreeNode node, int maxValue) {
    if (node == null) {
        return 0;
    }

    boolean addCurrent = node.val >= maxValue;
    maxValue = Math.max(node.val, maxValue);

    int leftCount = dfsPreOrder(node.left, maxValue);
    int rightCount = dfsPreOrder(node.right, maxValue);

    return leftCount + rightCount + (addCurrent ? 1 : 0);
}
```

## Example

```text
       3
      / \
    10   5
```

All three nodes are good. The maximum on the path to node 5 must not include node 10, because they belong to different branches.

**Output:** `3`

## Lessons Learned

### Ancestors vs. descendants

The initial postorder approach inspected descendants instead of ancestors. Whether a node is good depends only on its path from the root, not on its children.

### Global State vs. Path State

The second attempt used a shared `int[] maxValue`. This allowed changes in the left subtree to affect the right subtree incorrectly.

Java passes arguments by value. Passing a primitive `int` gives each recursive call an independent copy of the path maximum. Passing an array copies the reference, so its contents remain shared.

Unlike a global diameter or balance flag, the path maximum must remain independent across branches.

### Top-down and bottom-up recursion

- Top-down: pass the path maximum from parent to child.
- Bottom-up: return the number of good nodes from child to parent.

No shared counter or mutable wrapper is required.

## Correctness

At entry to each non-null recursive call, `maxValue` represents the maximum value among the node's ancestors (or `Integer.MIN_VALUE` for the root). Therefore, the comparison correctly identifies whether the current node is good. Updating the maximum preserves this invariant for both children. Each subtree returns its own count, and adding those counts and the current node's contribution counts every good node exactly once.

## Complexity

| Metric | Complexity |
| --- | --- |
| Time | O(n) |
| Auxiliary space | O(h) |
| Balanced tree space | O(log n) |
| Skewed tree space | O(n) |

Every node must be visited, even if an ancestor is not good. Each call performs constant work and uses constant stack space. At most O(h) recursive frames are active simultaneously, where h is the tree height. Extremely deep trees may cause `StackOverflowError` in Java; an iterative DFS can avoid this limitation.

## Edge Cases

- Single node.
- Equal values along a path.
- Negative values and boundary values.
- Increasing or decreasing skewed trees.
- Independent branches with different maxima.
- A good node below a non-good ancestor.
- Large balanced trees.
- Null root (handled defensively, although excluded by the problem constraints).
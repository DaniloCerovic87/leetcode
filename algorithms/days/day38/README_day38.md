# Day 38 - Sum of Left Leaves

## LeetCode 404 - Sum of Left Leaves (Easy)

Given the root of a binary tree, return the sum of all left leaves. A left leaf is a node with no children that is the left child of its parent. The root itself is never a left leaf.

## Example

```text
    3
   / \
  9   20
     /  \
    15   7
```

Output: `24` (9 + 15). Node 7 is a right leaf and is excluded.

## Constraints

- Number of nodes: 1 to 1,000.
- Node values: -1,000 to 1,000.

## Approach - Recursive DFS

Pass a boolean flag indicating whether the current node is the left child of its parent. Return the node's value if it is a left leaf; otherwise, recursively calculate and combine the sums of both subtrees.

## Solution

```java
public static int sumOfLeftLeaves(TreeNode root) {
    return preOrder(root, false);
}

private static int preOrder(TreeNode node, boolean isLeft) {
    if (node == null) {
        return 0;
    }

    if (isLeft && node.left == null && node.right == null) {
        return node.val;
    }

    int left = preOrder(node.left, true);
    int right = preOrder(node.right, false);

    return left + right;
}
```

## Correctness

A null subtree contributes zero. A left leaf contributes its value exactly once. A right leaf contributes zero because both its children are null. For an internal node, the recursive calls calculate the contributions of its disjoint subtrees, using the correct flag for each child. Adding these results counts every left leaf exactly once and excludes all other nodes. The initial flag is false, so the root is excluded even when it is a leaf.

## Complexity Analysis

| Complexity | Result |
|---|---|
| Time | O(n) |
| Auxiliary space | O(h) |
| Balanced tree space | O(log n) |
| Completely skewed tree space | O(n) |

Each node is visited once and requires constant work. The recursive call stack depends on the height `h` of the tree. No global accumulator or additional collection is required.


# Day 39 - Lowest Common Ancestor of a Binary Tree

## LeetCode 236 — Medium

### Problem

Given a binary tree and two distinct nodes `p` and `q`, return the lowest node that is an ancestor of both. A node may be its own ancestor. Return the existing node reference, not its value. The tree is not necessarily a BST.

Constraints: 2–100,000 nodes, unique values between -10^9 and 10^9, and both target nodes exist in the tree.

## Final solution — Recursive DFS

```java
public static TreeNode lowestCommonAncestor(
        TreeNode root, TreeNode p, TreeNode q) {

    if (root == null || root == p || root == q) {
        return root;
    }

    TreeNode left = lowestCommonAncestor(root.left, p, q);
    TreeNode right = lowestCommonAncestor(root.right, p, q);

    if (left != null && right != null) {
        return root;
    }

    return left != null ? left : right;
}
```

## Approach and correctness

Each recursive call returns null if neither target is in its subtree, the target itself if exactly one is present, or their LCA if both are present.

- An empty subtree returns null.
- If the current node is a target, return it immediately. If the other target is below it, the current node is already their LCA; otherwise the other target will be discovered elsewhere.
- If both child calls return non-null references, the targets lie in different child subtrees, so the current node is their lowest common ancestor.
- Otherwise propagate the non-null child result, or null if neither child found anything.

This invariant holds recursively and, since both targets exist, the root call returns their LCA. The parent does not need to distinguish a single target from an already discovered LCA when only one child returns a non-null result.

### Example

```text
          3
        /   \
       5     1
      / \   / \
     6   2 0   8
        / \
       7   4
```

For p = 7 and q = 4, node 2 receives two non-null results and returns itself. Nodes 5 and 3 propagate that result. For p = 5 and q = 4, the search stops at node 5, which is already the LCA.

## Refactoring and lessons learned

The initial base case incorrectly returned null for every non-target node, preventing traversal of its descendants. Only empty subtrees can be rejected immediately. Finding a target permits returning its reference without searching its descendants.

The initial correct implementation used a private recursive helper. The final version removes it because the public method already has all necessary parameters and the same return type. This is a readability refactoring, not an asymptotic optimization. Helpers remain useful when extra recursive state or initialization is required.

## Complexity

| Measure | Complexity |
|---|---|
| Worst-case time | O(n) |
| Auxiliary space | O(h) |
| Balanced tree space | O(log n) |
| Skewed tree space | O(n) |

Each visited node is processed once with constant work. The recursion stack follows the tree height h. Early returns can reduce the number of visited nodes but do not change worst-case complexity. Extremely deep trees may cause StackOverflowError in Java.

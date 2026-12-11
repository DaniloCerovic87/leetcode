# Day 32 - Binary Tree DFS Traversal

## Objectives

- Understand binary trees, recursive depth-first search (DFS), and the call stack.
- Implement preorder, inorder, and postorder traversal.
- Analyze time and auxiliary space complexity.

## Shared TreeNode class

```java
package days.day32;

public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    public TreeNode(int val) {
        this.val = val;
    }

    public TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
```

## 1. LeetCode 144 - Binary Tree Preorder Traversal

Visit the current node before traversing its left and right subtrees.

**Order:** Root -> Left -> Right

```java
public static List<Integer> preorderTraversal(TreeNode root) {
    List<Integer> result = new ArrayList<>();
    dfsPreOrder(root, result);
    return result;
}

private static void dfsPreOrder(TreeNode node, List<Integer> result) {
    if (node == null) {
        return;
    }

    result.add(node.val);
    dfsPreOrder(node.left, result);
    dfsPreOrder(node.right, result);
}
```

## 2. LeetCode 94 - Binary Tree Inorder Traversal

Traverse the left subtree, visit the current node, and traverse the right subtree.

**Order:** Left -> Root -> Right

```java
public static List<Integer> inorderTraversal(TreeNode root) {
    List<Integer> result = new ArrayList<>();
    dfsInorder(root, result);
    return result;
}

private static void dfsInorder(TreeNode node, List<Integer> result) {
    if (node == null) {
        return;
    }

    dfsInorder(node.left, result);
    result.add(node.val);
    dfsInorder(node.right, result);
}
```

Inorder traversal of a binary search tree produces values in sorted order.

## 3. LeetCode 145 - Binary Tree Postorder Traversal

Traverse both subtrees before visiting the current node.

**Order:** Left -> Right -> Root

```java
public static List<Integer> postorderTraversal(TreeNode root) {
    List<Integer> result = new ArrayList<>();
    dfsPostOrder(root, result);
    return result;
}

private static void dfsPostOrder(TreeNode node, List<Integer> result) {
    if (node == null) {
        return;
    }

    dfsPostOrder(node.left, result);
    dfsPostOrder(node.right, result);
    result.add(node.val);
}
```

All traversal classes use `java.util.List` and `java.util.ArrayList`.

## Example

```text
        10
       /  \
      5    20
     / \     \
    3   7     30
   /
  1
```

| Traversal | Result |
|---|---|
| Preorder | [10, 5, 3, 1, 7, 20, 30] |
| Inorder | [1, 3, 5, 7, 10, 20, 30] |
| Postorder | [1, 3, 7, 5, 30, 20, 10] |

## Complexity analysis

Let n be the number of nodes and h the height measured in edges.

| Metric | All three traversals |
|---|---|
| Time | O(n) |
| Auxiliary space (call stack) | O(h + 1) |
| Balanced tree auxiliary space | O(log n), asymptotically |
| Skewed tree auxiliary space | O(n) |
| Output space | O(n) |

Every non-null node is visited once. For a nonempty tree, there are n + 1 null child references, giving 2n + 1 recursive helper calls in total. Two recursive calls per node do not imply exponential complexity in n, because the calls process disjoint subtrees. The maximum simultaneous stack depth depends on the tree height, not the total number of calls.

## Key lessons

- The base case must check whether the current node is null, not whether it is a leaf. Leaves must also be visited.
- Create the result list once and pass the same reference through every recursive helper call.
- Calling the public traversal method recursively would create separate lists and discard their results unless explicitly combined. This was corrected in the preorder implementation.
- When a recursive call returns, execution resumes at the next statement in its caller.
- The position of `result.add(node.val)` determines the traversal order.
- Unlike binary search in a balanced BST, a complete traversal visits every node.

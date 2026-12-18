# Day 42 – Binary Tree Right Side View

## LeetCode 199 – Medium

Given the root of a binary tree, return the values visible from its right side, ordered from top to bottom.

## Approach – Breadth-First Search (BFS)

- Use an `ArrayDeque` as a FIFO queue.
- Capture the queue size before processing each level.
- Visit nodes from left to right and enqueue their non-null children.
- Append only the last node of each level directly to the result.
- Return an empty list for an empty tree.

## Solution

```java
public static List<Integer> rightSideView(TreeNode root) {
    List<Integer> result = new ArrayList<>();

    if (root == null) {
        return result;
    }

    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);

    while (!queue.isEmpty()) {
        int levelSize = queue.size();

        for (int i = 0; i < levelSize; i++) {
            TreeNode current = queue.remove();

            if (i == levelSize - 1) {
                result.add(current.val);
            }

            if (current.left != null) {
                queue.offer(current.left);
            }

            if (current.right != null) {
                queue.offer(current.right);
            }
        }

    }

    return result;
}
```

The optimized solution does not require Java 21-specific APIs.

## Complexity Analysis

Let `n` be the number of nodes, `w` the maximum width, and `h` the number of levels.

| Metric | Complexity |
| --- | --- |
| Time | O(n) |
| Auxiliary space | O(w) |
| Output space | O(h) |
| Total space | O(w + h), at most O(n) |

Each node is enqueued and removed once. The queue requires O(w) auxiliary space; no temporary level list is allocated. A skewed tree requires O(1) auxiliary space, while a complete tree can require O(n).

## Optimization

The original independently developed solution collected every level in an `ArrayList` and used `getLast()`. The final solution instead checks `i == levelSize - 1` and adds the last node directly to the result. This eliminates temporary level lists, reduces allocations and unnecessary writes, and preserves O(n) time and O(w) auxiliary space.

## Test Coverage

The exercise includes 15 test cases covering empty and single-node trees, complete and skewed trees, sparse trees, deeper left subtrees, negative and duplicate values, boundary values, and a complete tree of 100 nodes.

The solution was reviewed logically; test execution was not independently verified.

## Key Takeaways

- The rightmost node of a level is not necessarily in the right subtree of the root.
- Capturing the queue size separates consecutive BFS levels.
- BFS can be adapted to return selected values instead of every node.
- Optimal asymptotic complexity does not rule out improvements in allocation overhead.

# Day 41 -- Breadth-First Search (BFS)

## Problems completed

  -----------------------------------------------------------------------------------------------------------------
  Problem                                             Difficulty              Approach
  --------------------------------------------------- ----------------------- -------------------------------------
  LC102 -- Binary Tree Level Order Traversal          Medium                  Level-by-level BFS

  LC103 -- Binary Tree Zigzag Level Order Traversal   Medium                  BFS with alternating reversed views
  -----------------------------------------------------------------------------------------------------------------

Both solutions were developed independently on the first attempt.

## BFS fundamentals

BFS visits nodes level by level using a FIFO queue. Recursive DFS instead explores branches by depth using the call stack. In Java, `Queue<TreeNode> queue = new ArrayDeque<>();` is a natural choice for BFS. No visited set is necessary for an ordinary binary tree.

The key invariant is that at the beginning of each outer iteration, the queue contains exactly the nodes of the current level. Save its size before processing any nodes. Children are appended at the tail and belong to the next level. Process exactly the saved number of nodes, not the changing queue size.

## LC102 -- Binary Tree Level Order Traversal

Return the values grouped by level, from left to right. An empty tree returns an empty list. Example: a root 3 with children 9 and 20, where 20 has children 15 and 7, produces `[[3], [9, 20], [15, 7]]`.

``` java
public static List<List<Integer>> levelOrder(TreeNode root) {
    List<List<Integer>> result = new ArrayList<>();
    if (root == null) {
        return result;
    }
    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);
    while (!queue.isEmpty()) {
        int levelSize = queue.size();
        List<Integer> level = new ArrayList<>(levelSize);
        for (int i = 0; i < levelSize; i++) {
            TreeNode current = queue.remove();
            level.add(current.val);
            if (current.left != null) {
                queue.offer(current.left);
            }
            if (current.right != null) {
                queue.offer(current.right);
            }
        }
        result.add(level);
    }
    return result;
}
```

## LC103 -- Binary Tree Zigzag Level Order Traversal

Return the same level groups but alternate their output direction, starting from left to right. The previous example produces `[[3], [20, 9], [15, 7]]`.

Keep the traversal order unchanged and reverse the view of every second level. This separates traversal from output ordering and avoids complex deque manipulation.

``` java
public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
    List<List<Integer>> result = new ArrayList<>();
    if (root == null) {
        return result;
    }
    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);
    boolean reversedLevel = false;
    while (!queue.isEmpty()) {
        int levelSize = queue.size();
        List<Integer> level = new ArrayList<>(levelSize);
        for (int i = 0; i < levelSize; i++) {
            TreeNode node = queue.remove();
            if (node.left != null) {
                queue.offer(node.left);
            }
            if (node.right != null) {
                queue.offer(node.right);
            }
            level.add(node.val);
        }
        if (reversedLevel) {
            level = level.reversed();
        }
        reversedLevel = !reversedLevel;
        result.add(level);
    }
    return result;
}
```

Requires Java 21 or later for `List.reversed()`.

## Complexity

Let n be the number of nodes, w the maximum level width, and h the tree height.

  Metric                              LC102   LC103
  ----------------------------------- ------- -------
  Time                                O(n)    O(n)
  Auxiliary space, excluding output   O(w)    O(w)
  Output space                        O(n)    O(n)
  Total space                         O(n)    O(n)

The nested loops do not imply quadratic time: their inner iteration counts sum to n. Every node is enqueued and removed once. The queue can contain parts of two adjacent levels, but its size is bounded by 2w. A perfect binary tree requires O(n) queue space, while a skewed tree requires O(1). Recursive DFS instead requires O(h) stack space.

## Java API lessons

-   `ArrayDeque` implements `Deque`, which extends `Queue`. It does not implement `List`.
-   `offer()` appends at the tail; `poll()` and `remove()` remove from the head. On an empty queue, `poll()` returns null and `remove()` throws `NoSuchElementException`.
-   `remove()` is appropriate here because the saved level size guarantees an available element at each removal, and only non-null nodes are enqueued.
-   `Deque` exposes operations at both ends, including `offerFirst`, `offerLast`, `pollFirst`, and `pollLast`.
-   `Collections.reverse(level)` reverses a mutable list in place in O(k) time and O(1) auxiliary space for an ArrayList of size k.
-   `level.reversed()` returns a reverse-order view in Java 21+. For ArrayList, creating the view takes O(1) time and space. It is not an independent copy; changes through a mutable view can affect its backing list.
-   Even using `Collections.reverse` on alternate levels preserves O(n) overall time, since the sum of their lengths is at most n.
-   Preallocating each level with `new ArrayList<>(levelSize)` avoids resizing while collecting values.
-   Neither solution needs a helper method.

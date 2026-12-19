# Day 43 - Average of Levels in Binary Tree

## LeetCode 637 - Easy

Given a binary tree, return the average value of the nodes at each level, from top to bottom. Answers within 10\^-5 of the expected value are accepted.

### Example

``` text
    3
   / \
  9   20
     /  \
    15   7
```

Output: `[3.0, 14.5, 11.0]`

### Constraints

-   Number of nodes: 1 to 10,000.
-   Node values: signed 32-bit integers.

## Final solution (Java)

``` java
public static List<Double> averageOfLevels(TreeNode root) {
    List<Double> result = new ArrayList<>();

    if (root == null) {
        return result;
    }

    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);

    while (!queue.isEmpty()) {
        int levelSize = queue.size();
        long sum = 0;

        for (int i = 0; i < levelSize; i++) {
            TreeNode current = queue.remove();
            sum += current.val;

            if (current.left != null) {
                queue.offer(current.left);
            }

            if (current.right != null) {
                queue.offer(current.right);
            }
        }

        result.add((double) sum / levelSize);
    }

    return result;
}
```

## Approach: Breadth-First Search (BFS)

-   Use an `ArrayDeque` as a FIFO queue.
-   Capture the queue size before processing each level.
-   Process exactly that many nodes, accumulating their values and enqueuing their non-null children.
-   Divide the sum by the captured level size and append the average.
-   Reset the sum for each new level.

## Optimization

The original solution stored every value in a `List<Double>` and used a stream to calculate the sum. The final solution accumulates the sum directly, avoiding temporary lists, per-node boxing and unboxing, and an additional traversal of each level. Both approaches have the same asymptotic complexity.

## Numeric safety

An `int` accumulator can overflow. A `long` accumulator safely holds the sum: its absolute value is bounded by 10,000 × 2\^31 = 21,474,836,480,000. Casting the sum to `double` before division prevents integer truncation. A `double` accumulator would also be safe for these constraints because every possible integer sum is within the exact integer range of binary64 (up to 2\^53 in magnitude). The final fractional average may require rounding.

## Complexity

  Metric            Complexity
  ----------------- ------------
  Time              O(n)
  Auxiliary space   O(w)
  Output space      O(h)

Here, n is the number of nodes, w is the maximum tree width, and h is the number of levels. Every node is enqueued and removed once. The queue may contain nodes from two adjacent levels but remains O(w). The sum requires O(1) extra space.

## Key takeaway

Reuse the BFS level-order pattern, but retain only the information required by the problem. Computing a level average requires a running sum and a node count, not a list of all values.

package days.day41;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.ArrayDeque;

public class BinaryTreeZigzagLevelOrderTraversal {

    /*
     * LeetCode 103 - Binary Tree Zigzag Level Order Traversal
     * Difficulty: Medium
     *
     * Given the root of a binary tree, return the zigzag
     * level order traversal of its nodes' values.
     *
     * Traverse the first level from left to right,
     * the second level from right to left, and continue
     * alternating the direction for each subsequent level.
     *
     * Example:
     *
     *         3
     *        / \
     *       9   20
     *          /  \
     *         15   7
     *
     * Output: [[3], [20, 9], [15, 7]]
     *
     * Constraints:
     * - The number of nodes is in the range [0, 2000].
     * - -100 <= Node.val <= 100
     *
     * Requires Java 21+ for List.reversed().
     */

    public static class TreeNode {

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

    public static void main(String[] args) {

        // Test 1: Empty tree
        test(null, List.of());

        // Test 2: Single node
        test(new TreeNode(1), List.of(List.of(1)));

        // Test 3: Root with two children
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        new TreeNode(3)),
                List.of(List.of(1), List.of(3, 2))
        );

        // Test 4: LeetCode example
        test(
                new TreeNode(3,
                        new TreeNode(9),
                        new TreeNode(20,
                                new TreeNode(15),
                                new TreeNode(7))),
                List.of(
                        List.of(3),
                        List.of(20, 9),
                        List.of(15, 7))
        );

        // Test 5: Only left child
        test(
                new TreeNode(1, new TreeNode(2), null),
                List.of(List.of(1), List.of(2))
        );

        // Test 6: Only right child
        test(
                new TreeNode(1, null, new TreeNode(3)),
                List.of(List.of(1), List.of(3))
        );

        // Test 7: Perfect binary tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(4),
                                new TreeNode(5)),
                        new TreeNode(3,
                                new TreeNode(6),
                                new TreeNode(7))),
                List.of(
                        List.of(1),
                        List.of(3, 2),
                        List.of(4, 5, 6, 7))
        );

        // Test 8: Left-skewed tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(3,
                                        new TreeNode(4),
                                        null),
                                null),
                        null),
                List.of(
                        List.of(1),
                        List.of(2),
                        List.of(3),
                        List.of(4))
        );

        // Test 9: Right-skewed tree
        test(
                new TreeNode(1,
                        null,
                        new TreeNode(2,
                                null,
                                new TreeNode(3,
                                        null,
                                        new TreeNode(4)))),
                List.of(
                        List.of(1),
                        List.of(2),
                        List.of(3),
                        List.of(4))
        );

        // Test 10: Sparse binary tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                null,
                                new TreeNode(4)),
                        new TreeNode(3,
                                new TreeNode(5),
                                null)),
                List.of(
                        List.of(1),
                        List.of(3, 2),
                        List.of(4, 5))
        );

        // Test 11: Negative values
        test(
                new TreeNode(-1,
                        new TreeNode(-2,
                                new TreeNode(-4),
                                null),
                        new TreeNode(-3)),
                List.of(
                        List.of(-1),
                        List.of(-3, -2),
                        List.of(-4))
        );

        // Test 12: Duplicate values
        test(
                new TreeNode(5,
                        new TreeNode(5,
                                new TreeNode(5),
                                new TreeNode(5)),
                        new TreeNode(5)),
                List.of(
                        List.of(5),
                        List.of(5, 5),
                        List.of(5, 5))
        );

        // Test 13: Four levels with alternating directions
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(4,
                                        new TreeNode(8),
                                        new TreeNode(9)),
                                new TreeNode(5)),
                        new TreeNode(3,
                                new TreeNode(6),
                                new TreeNode(7,
                                        new TreeNode(10),
                                        new TreeNode(11)))),
                List.of(
                        List.of(1),
                        List.of(3, 2),
                        List.of(4, 5, 6, 7),
                        List.of(11, 10, 9, 8))
        );

        // Test 14: Boundary values
        test(
                new TreeNode(0,
                        new TreeNode(-100),
                        new TreeNode(100)),
                List.of(
                        List.of(0),
                        List.of(100, -100))
        );

        // Test 15: Large complete binary tree
        int n = 2000;
        TreeNode[] nodes = new TreeNode[n];

        for (int i = 0; i < n; i++) {
            nodes[i] = new TreeNode(i % 201 - 100);
        }

        for (int i = 0; i < n; i++) {

            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < n) {
                nodes[i].left = nodes[left];
            }

            if (right < n) {
                nodes[i].right = nodes[right];
            }
        }

        List<List<Integer>> expected = new ArrayList<>();

        int start = 0;
        int levelSize = 1;
        boolean leftToRight = true;

        while (start < n) {

            List<Integer> level = new ArrayList<>();
            int end = Math.min(start + levelSize, n);

            if (leftToRight) {
                for (int i = start; i < end; i++) {
                    level.add(nodes[i].val);
                }
            } else {
                for (int i = end - 1; i >= start; i--) {
                    level.add(nodes[i].val);
                }
            }

            expected.add(level);

            start = end;
            levelSize *= 2;
            leftToRight = !leftToRight;
        }

        test(nodes[0], expected);

        System.out.println("All 15 tests passed.");
    }

    private static void test(
            TreeNode root,
            List<List<Integer>> expected) {

        List<List<Integer>> actual = zigzagLevelOrder(root);

        if (!expected.equals(actual)) {
            throw new AssertionError(
                    "Expected: " + expected +
                    "\nActual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}
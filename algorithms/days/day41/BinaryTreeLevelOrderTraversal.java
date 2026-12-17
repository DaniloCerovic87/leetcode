package days.day41;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.ArrayDeque;

public class BinaryTreeLevelOrderTraversal {

    /*
     * LeetCode 102 - Binary Tree Level Order Traversal
     * Difficulty: Medium
     *
     * Given the root of a binary tree, return the level
     * order traversal of its nodes' values.
     *
     * Nodes must be grouped by level, from left to right,
     * starting from the root.
     *
     * Example:
     *
     *         3
     *        / \
     *       9   20
     *          /  \
     *         15   7
     *
     * Output: [[3], [9, 20], [15, 7]]
     *
     * Constraints:
     * - The number of nodes is in the range [0, 2000].
     * - -1000 <= Node.val <= 1000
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
                List.of(List.of(1), List.of(2, 3))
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
                        List.of(9, 20),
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
                        List.of(2, 3),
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
                        List.of(2, 3),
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
                        List.of(-2, -3),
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

        // Test 13: Uneven subtree depths
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(4,
                                        new TreeNode(6),
                                        null),
                                null),
                        new TreeNode(3,
                                null,
                                new TreeNode(5))),
                List.of(
                        List.of(1),
                        List.of(2, 3),
                        List.of(4, 5),
                        List.of(6))
        );

        // Test 14: Boundary values
        test(
                new TreeNode(0,
                        new TreeNode(-1000),
                        new TreeNode(1000)),
                List.of(
                        List.of(0),
                        List.of(-1000, 1000))
        );

        // Test 15: Large complete binary tree
        int n = 2000;
        TreeNode[] nodes = new TreeNode[n];

        for (int i = 0; i < n; i++) {
            nodes[i] = new TreeNode(i - 1000);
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

        while (start < n) {

            List<Integer> level = new ArrayList<>();
            int end = Math.min(start + levelSize, n);

            for (int i = start; i < end; i++) {
                level.add(i - 1000);
            }

            expected.add(level);

            start = end;
            levelSize *= 2;
        }

        test(nodes[0], expected);

        System.out.println("All 15 tests passed.");
    }

    private static void test(
            TreeNode root,
            List<List<Integer>> expected) {

        List<List<Integer>> actual = levelOrder(root);

        if (!expected.equals(actual)) {
            throw new AssertionError(
                    "Expected: " + expected +
                    "\nActual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}
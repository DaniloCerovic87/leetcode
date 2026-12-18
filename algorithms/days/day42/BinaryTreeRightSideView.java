package days.day42;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class BinaryTreeRightSideView {

    /*
     * LeetCode 199 - Binary Tree Right Side View
     * Difficulty: Medium
     *
     * Given the root of a binary tree, imagine yourself
     * standing on the right side of it.
     *
     * Return the values of the nodes you can see,
     * ordered from top to bottom.
     *
     * Example 1:
     *
     *         1
     *        / \
     *       2   3
     *        \   \
     *         5   4
     *
     * Output: [1, 3, 4]
     *
     * Example 2:
     *
     *         1
     *        / \
     *       2   3
     *      /
     *     4
     *    /
     *   5
     *
     * Output: [1, 3, 4, 5]
     *
     * Example 3:
     *
     * Input: root = []
     * Output: []
     *
     * Constraints:
     * - The number of nodes is in the range [0, 100].
     * - -100 <= Node.val <= 100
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

    public static void main(String[] args) {

        // Test 1: Empty tree
        test(null, List.of());

        // Test 2: Single node
        test(new TreeNode(1), List.of(1));

        // Test 3: Root with two children
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        new TreeNode(3)),
                List.of(1, 3)
        );

        // Test 4: LeetCode example
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                null,
                                new TreeNode(5)),
                        new TreeNode(3,
                                null,
                                new TreeNode(4))),
                List.of(1, 3, 4)
        );

        // Test 5: Only left child
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        null),
                List.of(1, 2)
        );

        // Test 6: Only right child
        test(
                new TreeNode(1,
                        null,
                        new TreeNode(3)),
                List.of(1, 3)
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
                List.of(1, 3, 7)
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
                List.of(1, 2, 3, 4)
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
                List.of(1, 2, 3, 4)
        );

        // Test 10: Left subtree is deeper
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(4,
                                        new TreeNode(5),
                                        null),
                                null),
                        new TreeNode(3)),
                List.of(1, 3, 4, 5)
        );

        // Test 11: Negative values
        test(
                new TreeNode(-1,
                        new TreeNode(-2,
                                new TreeNode(-4),
                                null),
                        new TreeNode(-3)),
                List.of(-1, -3, -4)
        );

        // Test 12: Duplicate values
        test(
                new TreeNode(5,
                        new TreeNode(5,
                                new TreeNode(5),
                                new TreeNode(5)),
                        new TreeNode(5)),
                List.of(5, 5, 5)
        );

        // Test 13: Sparse tree with uneven depths
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                null,
                                new TreeNode(4,
                                        null,
                                        new TreeNode(6))),
                        new TreeNode(3,
                                new TreeNode(5),
                                null)),
                List.of(1, 3, 5, 6)
        );

        // Test 14: Boundary values
        test(
                new TreeNode(0,
                        new TreeNode(-100),
                        new TreeNode(100)),
                List.of(0, 100)
        );

        // Test 15: Large complete binary tree
        int n = 100;
        TreeNode[] nodes = new TreeNode[n];

        for (int i = 0; i < n; i++) {
            nodes[i] = new TreeNode(i + 1);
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

        test(
                nodes[0],
                List.of(1, 3, 7, 15, 31, 63, 100)
        );

        System.out.println("All 15 tests passed.");
    }

    private static void test(
            TreeNode root,
            List<Integer> expected) {

        List<Integer> actual = rightSideView(root);

        if (!expected.equals(actual)) {
            throw new AssertionError(
                    "Expected: " + expected +
                            "\nActual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}
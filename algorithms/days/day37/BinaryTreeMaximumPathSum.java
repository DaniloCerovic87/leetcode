package days.day37;

/*
 * LeetCode 124 - Binary Tree Maximum Path Sum
 * Difficulty: Hard
 *
 * A path in a binary tree is a sequence of nodes where
 * each pair of adjacent nodes has an edge connecting them.
 *
 * A node can appear in the sequence at most once.
 * The path does not necessarily need to pass through
 * the root.
 *
 * The path sum is the sum of the node values in the path.
 *
 * Given the root of a binary tree, return the maximum
 * path sum of any non-empty path.
 *
 * Example 1:
 *
 *        1
 *       / \
 *      2   3
 *
 * Output: 6
 * Explanation: 2 + 1 + 3 = 6
 *
 * Example 2:
 *
 *         -10
 *         / \
 *        9   20
 *           /  \
 *          15   7
 *
 * Output: 42
 * Explanation: 15 + 20 + 7 = 42
 *
 * Example 3:
 *
 *        -5
 *        / \
 *      -2  -3
 *
 * Output: -2
 *
 * Constraints:
 * - The number of nodes is in the range [1, 30000].
 * - Each node's value is between -1000 and 1000.
 */

public class BinaryTreeMaximumPathSum {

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

    public static int maxPathSum(TreeNode root) {
        int[] max = new int[]{Integer.MIN_VALUE};
        dfsPostOrder(root, max);
        return max[0];
    }

    private static int dfsPostOrder(TreeNode node, int[] max) {
        if (node == null) {
            return 0;
        }

        int left = Math.max(0, dfsPostOrder(node.left, max));
        int right = Math.max(0, dfsPostOrder(node.right, max));

        max[0] = Math.max(max[0], left + right + node.val);

        return Math.max(left, right) + node.val;
    }

    public static void main(String[] args) {

        // Test 1: Single positive node
        test(new TreeNode(5), 5);

        // Test 2: Single negative node
        test(new TreeNode(-5), -5);

        // Test 3: Single zero node
        test(new TreeNode(0), 0);

        // Test 4: LeetCode example 1
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        new TreeNode(3)),
                6
        );

        // Test 5: LeetCode example 2
        test(
                new TreeNode(-10,
                        new TreeNode(9),
                        new TreeNode(20,
                                new TreeNode(15),
                                new TreeNode(7))),
                42
        );

        // Test 6: All negative values
        test(
                new TreeNode(-5,
                        new TreeNode(-2),
                        new TreeNode(-3)),
                -2
        );

        // Test 7: Negative left child
        test(
                new TreeNode(2,
                        new TreeNode(-1),
                        new TreeNode(3)),
                5
        );

        // Test 8: Negative right child
        test(
                new TreeNode(5,
                        new TreeNode(4),
                        new TreeNode(-10)),
                9
        );

        // Test 9: Root alone is the best path
        test(
                new TreeNode(10,
                        new TreeNode(-5),
                        new TreeNode(-3)),
                10
        );

        // Test 10: Left-skewed tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(3,
                                        new TreeNode(4), null),
                                null),
                        null),
                10
        );

        // Test 11: Right-skewed tree with mixed values
        test(
                new TreeNode(-2,
                        null,
                        new TreeNode(3,
                                null,
                                new TreeNode(4,
                                        null,
                                        new TreeNode(-1)))),
                7
        );

        // Test 12: Maximum path inside a subtree
        test(
                new TreeNode(-100,
                        new TreeNode(5,
                                new TreeNode(10),
                                new TreeNode(15)),
                        new TreeNode(1)),
                30
        );

        // Test 13: Complete binary tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(4),
                                new TreeNode(5)),
                        new TreeNode(3,
                                new TreeNode(6),
                                new TreeNode(7))),
                18
        );

        // Test 14: Boundary values
        test(
                new TreeNode(1000,
                        new TreeNode(-1000),
                        new TreeNode(1000)),
                2000
        );

        // Test 15: Large complete binary tree
        int size = 30000;
        TreeNode[] nodes = new TreeNode[size];

        for (int i = 0; i < size; i++) {
            nodes[i] = new TreeNode(1);
        }

        for (int i = 0; i < size; i++) {
            int leftIndex = 2 * i + 1;
            int rightIndex = 2 * i + 2;

            if (leftIndex < size) {
                nodes[i].left = nodes[leftIndex];
            }

            if (rightIndex < size) {
                nodes[i].right = nodes[rightIndex];
            }
        }

        test(nodes[0], 29);

        System.out.println("All 15 tests passed.");
    }

    private static void test(TreeNode root, int expected) {
        int actual = maxPathSum(root);

        if (actual != expected) {
            throw new AssertionError(
                    "Test failed."
                            + "\nExpected: " + expected
                            + "\nActual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}
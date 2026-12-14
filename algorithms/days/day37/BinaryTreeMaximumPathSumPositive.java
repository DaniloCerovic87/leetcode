package days.day37;

public class BinaryTreeMaximumPathSumPositive {

    /*
     * Binary Tree Maximum Path Sum - Positive Values Only
     *
     * Simplified version of LeetCode 124.
     *
     * Given the root of a binary tree containing only positive
     * integer values, return the maximum path sum.
     *
     * A path is a sequence of connected nodes where:
     * - Each pair of adjacent nodes is connected by an edge.
     * - Each node can appear at most once.
     * - The path can start and end at any node.
     * - The path does not need to pass through the root.
     * - A path must contain at least one node.
     *
     * Example 1:
     *
     *       1
     *      / \
     *     2   3
     *
     * Output: 6
     * Explanation: 2 -> 1 -> 3
     *
     * Example 2:
     *
     *         1
     *        / \
     *       5   2
     *      / \
     *     10  20
     *
     * Output: 35
     * Explanation: 10 -> 5 -> 20
     *
     * Example 3:
     *
     *       5
     *      / \
     *     3   8
     *    / \ / \
     *   2  4 6  9
     *
     * Output: 29
     * Explanation: 4 -> 3 -> 5 -> 8 -> 9
     *
     * Constraints:
     * - The number of nodes is in the range [1, 30000].
     * - 1 <= Node.val <= 1000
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

    public static int maxPathSum(TreeNode root) {
        int[] max = new int[]{0};
        dfsPostOrder(root, max);
        return max[0];
    }

    private static int dfsPostOrder(TreeNode node, int[] max) {
        if (node == null) {
            return 0;
        }

        int left = dfsPostOrder(node.left, max);
        int right = dfsPostOrder(node.right, max);

        max[0] = Math.max(max[0], left + right + node.val);

        return Math.max(left, right) + node.val;
    }

    public static void main(String[] args) {

        // Test 1: Single node
        test(new TreeNode(5), 5);

        // Test 2: Only left child
        test(new TreeNode(1,
                new TreeNode(2),
                null), 3);

        // Test 3: Only right child
        test(new TreeNode(1,
                null,
                new TreeNode(3)), 4);

        // Test 4: Two children
        test(new TreeNode(1,
                new TreeNode(2),
                new TreeNode(3)), 6);

        // Test 5: Balanced tree
        test(new TreeNode(5,
                new TreeNode(3,
                        new TreeNode(2),
                        new TreeNode(4)),
                new TreeNode(8,
                        new TreeNode(6),
                        new TreeNode(9))), 29);

        // Test 6: Maximum path does not include the root
        test(new TreeNode(1,
                new TreeNode(5,
                        new TreeNode(10),
                        new TreeNode(20)),
                new TreeNode(2)), 35);

        // Test 7: Maximum path inside the right subtree
        test(new TreeNode(1,
                new TreeNode(2),
                new TreeNode(5,
                        new TreeNode(20),
                        new TreeNode(30))), 55);

        // Test 8: Left-skewed tree
        test(new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(3,
                                new TreeNode(4),
                                null),
                        null),
                null), 10);

        // Test 9: Right-skewed tree
        test(new TreeNode(1,
                null,
                new TreeNode(2,
                        null,
                        new TreeNode(3,
                                null,
                                new TreeNode(4)))), 10);

        // Test 10: All nodes have the same value
        test(new TreeNode(5,
                new TreeNode(5,
                        new TreeNode(5),
                        new TreeNode(5)),
                new TreeNode(5,
                        new TreeNode(5),
                        new TreeNode(5))), 25);

        // Test 11: Large root value
        test(new TreeNode(1000,
                new TreeNode(1),
                new TreeNode(1)), 1002);

        // Test 12: Maximum allowed node values
        test(new TreeNode(1000,
                new TreeNode(1000),
                new TreeNode(1000)), 3000);

        // Test 13: Zigzag tree
        test(new TreeNode(1,
                new TreeNode(2,
                        null,
                        new TreeNode(3,
                                new TreeNode(4,
                                        null,
                                        new TreeNode(5)),
                                null)),
                null), 15);

        // Test 14: Asymmetric tree
        test(new TreeNode(10,
                new TreeNode(5,
                        new TreeNode(3,
                                new TreeNode(1),
                                null),
                        new TreeNode(7)),
                new TreeNode(20,
                        null,
                        new TreeNode(30))), 72);

        // Test 15: Large complete binary tree
        int n = 30000;
        TreeNode[] nodes = new TreeNode[n];

        for (int i = 0; i < n; i++) {
            nodes[i] = new TreeNode(1);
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

        test(nodes[0], 29);

        System.out.println("All tests passed.");
    }

    private static void test(TreeNode root, int expected) {
        int actual = maxPathSum(root);

        if (actual != expected) {
            throw new AssertionError(
                    "Expected: " + expected +
                            ", actual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}
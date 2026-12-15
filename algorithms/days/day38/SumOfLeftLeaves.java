package days.day38;

public class SumOfLeftLeaves {

    /*
     * LeetCode 404 - Sum of Left Leaves
     * Difficulty: Easy
     *
     * Given the root of a binary tree, return the sum
     * of all left leaves.
     *
     * A leaf is a node with no children.
     *
     * A left leaf is a leaf that is the left child
     * of another node.
     *
     * Example 1:
     *
     *       3
     *      / \
     *     9   20
     *        /  \
     *       15   7
     *
     * Output: 24
     * Explanation: 9 + 15 = 24
     *
     * Example 2:
     *
     *       1
     *
     * Output: 0
     * Explanation: The root is not a left leaf.
     *
     * Example 3:
     *
     *       1
     *      / \
     *     2   3
     *    / \
     *   4   5
     *
     * Output: 4
     *
     * Constraints:
     * - The number of nodes is in the range [1, 1000].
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

    public static int sumOfLeftLeaves(TreeNode root) {
        return preOrder(root, false);
    }

    private static int preOrder(TreeNode node, boolean isLeft) {
        if (node == null) {
            return 0;
        }

        if (isLeft && node.left == null && node.right == null) {
            return node.val;
        }

        int left = preOrder(node.left, true);
        int right = preOrder(node.right, false);

        return left + right;
    }

    public static void main(String[] args) {

        // Test 1: Single node
        test(new TreeNode(1), 0);

        // Test 2: Only left child
        test(new TreeNode(1,
                new TreeNode(2),
                null), 2);

        // Test 3: Only right child
        test(new TreeNode(1,
                null,
                new TreeNode(3)), 0);

        // Test 4: Two children
        test(new TreeNode(1,
                new TreeNode(2),
                new TreeNode(3)), 2);

        // Test 5: LeetCode example
        test(new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20,
                        new TreeNode(15),
                        new TreeNode(7))), 24);

        // Test 6: Left child is not a leaf
        test(new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(4),
                        new TreeNode(5)),
                new TreeNode(3)), 4);

        // Test 7: Perfect binary tree
        test(new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(4),
                        new TreeNode(5)),
                new TreeNode(3,
                        new TreeNode(6),
                        new TreeNode(7))), 10);

        // Test 8: Left-skewed tree
        test(new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(3,
                                new TreeNode(4),
                                null),
                        null),
                null), 4);

        // Test 9: Right-skewed tree
        test(new TreeNode(1,
                null,
                new TreeNode(2,
                        null,
                        new TreeNode(3,
                                null,
                                new TreeNode(4)))), 0);

        // Test 10: Negative values
        test(new TreeNode(-1,
                new TreeNode(-2),
                new TreeNode(-3,
                        new TreeNode(-4),
                        new TreeNode(-5))), -6);

        // Test 11: Positive and negative left leaves
        test(new TreeNode(10,
                new TreeNode(-5),
                new TreeNode(20,
                        new TreeNode(8),
                        new TreeNode(30))), 3);

        // Test 12: Left leaves with zero values
        test(new TreeNode(5,
                new TreeNode(0),
                new TreeNode(10,
                        new TreeNode(0),
                        new TreeNode(20))), 0);

        // Test 13: Left child with only a right child
        test(new TreeNode(1,
                new TreeNode(2,
                        null,
                        new TreeNode(3)),
                null), 0);

        // Test 14: Boundary values
        test(new TreeNode(1000,
                new TreeNode(-1000),
                new TreeNode(1000,
                        new TreeNode(-1000),
                        new TreeNode(1000))), -2000);

        // Test 15: Large complete binary tree
        int n = 1000;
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

        test(nodes[0], 250);

        System.out.println("All 15 tests passed.");
    }

    private static void test(TreeNode root, int expected) {
        int actual = sumOfLeftLeaves(root);

        if (actual != expected) {
            throw new AssertionError(
                    "Expected: " + expected +
                            ", actual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}
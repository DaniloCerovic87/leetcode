package days.day40;

public class SumRootToLeafNumbers {

    /*
     * LeetCode 129 - Sum Root to Leaf Numbers
     * Difficulty: Medium
     *
     * You are given the root of a binary tree containing
     * digits from 0 to 9 only.
     *
     * Each root-to-leaf path represents a number.
     *
     * Return the total sum of all root-to-leaf numbers.
     *
     * A leaf is a node with no children.
     *
     * Example 1:
     *
     *       1
     *      / \
     *     2   3
     *
     * Root-to-leaf numbers: 12, 13
     * Output: 25
     *
     * Example 2:
     *
     *         4
     *        / \
     *       9   0
     *      / \
     *     5   1
     *
     * Root-to-leaf numbers: 495, 491, 40
     * Output: 1026
     *
     * Constraints:
     * - The number of nodes is in the range [1, 1000].
     * - 0 <= Node.val <= 9
     * - The depth of the tree does not exceed 10.
     * - The answer fits in a 32-bit signed integer.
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

    public static int sumNumbers(TreeNode root) {
        return dfsPreOrder(root, 0);
    }

    private static int dfsPreOrder(TreeNode node, int currentValue) {

        if (node == null) {
            return 0;
        }

        currentValue = currentValue * 10 + node.val;

        if (node.left == null && node.right == null) {
            return currentValue;
        }

        int leftSum = dfsPreOrder(node.left, currentValue);
        int rightSum = dfsPreOrder(node.right, currentValue);

        return leftSum + rightSum;
    }

    public static void main(String[] args) {

        // Test 1: Single node
        test(new TreeNode(5), 5);

        // Test 2: Single zero node
        test(new TreeNode(0), 0);

        // Test 3: Root with two children
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        new TreeNode(3)),
                25
        );

        // Test 4: LeetCode example
        test(
                new TreeNode(4,
                        new TreeNode(9,
                                new TreeNode(5),
                                new TreeNode(1)),
                        new TreeNode(0)),
                1026
        );

        // Test 5: Only left child
        test(
                new TreeNode(7,
                        new TreeNode(3),
                        null),
                73
        );

        // Test 6: Only right child
        test(
                new TreeNode(7,
                        null,
                        new TreeNode(3)),
                73
        );

        // Test 7: Left-skewed tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(3,
                                        new TreeNode(4),
                                        null),
                                null),
                        null),
                1234
        );

        // Test 8: Right-skewed tree
        test(
                new TreeNode(9,
                        null,
                        new TreeNode(8,
                                null,
                                new TreeNode(7))),
                987
        );

        // Test 9: Leading zero
        test(
                new TreeNode(0,
                        new TreeNode(1),
                        new TreeNode(2)),
                3
        );

        // Test 10: Trailing zeros
        test(
                new TreeNode(1,
                        new TreeNode(0),
                        new TreeNode(0)),
                20
        );

        // Test 11: All nodes are zero
        test(
                new TreeNode(0,
                        new TreeNode(0,
                                new TreeNode(0),
                                new TreeNode(0)),
                        new TreeNode(0)),
                0
        );

        // Test 12: Perfect binary tree
        // 124 + 125 + 136 + 137 = 522
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(4),
                                new TreeNode(5)),
                        new TreeNode(3,
                                new TreeNode(6),
                                new TreeNode(7))),
                522
        );

        // Test 13: Paths of different lengths
        // 102 + 13 = 115
        test(
                new TreeNode(1,
                        new TreeNode(0,
                                new TreeNode(2),
                                null),
                        new TreeNode(3)),
                115
        );

        // Test 14: Maximum digit values
        // 999 + 999 + 999 + 999 = 3996
        test(
                new TreeNode(9,
                        new TreeNode(9,
                                new TreeNode(9),
                                new TreeNode(9)),
                        new TreeNode(9,
                                new TreeNode(9),
                                new TreeNode(9))),
                3996
        );

        // Test 15: Large complete binary tree
        // 1000 nodes, 500 leaves.
        // Internal nodes contain 0, leaves contain 1.
        int n = 1000;
        TreeNode[] nodes = new TreeNode[n];

        for (int i = 0; i < n; i++) {
            nodes[i] = new TreeNode(i < n / 2 ? 0 : 1);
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

        test(nodes[0], 500);

        System.out.println("All 15 tests passed.");
    }

    private static void test(TreeNode root, int expected) {

        int actual = sumNumbers(root);

        if (actual != expected) {
            throw new AssertionError(
                    "Expected: " + expected +
                            ", actual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}
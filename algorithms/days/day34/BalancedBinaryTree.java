
package days.day34;

/**
 * LeetCode 110 - Balanced Binary Tree
 * Difficulty: Easy
 * <p>
 * Given a binary tree, determine if it is
 * height-balanced.
 * <p>
 * A height-balanced binary tree is a binary tree
 * in which the height of the left and right
 * subtrees of every node differs by no more than 1.
 * <p>
 * Example 1:
 * <p>
 * 3
 * / \
 * 9   20
 * /  \
 * 15   7
 * <p>
 * Input: root = [3,9,20,null,null,15,7]
 * Output: true
 * <p>
 * Example 2:
 * <p>
 * 1
 * / \
 * 2   2
 * / \
 * 3   3
 * / \
 * 4   4
 * <p>
 * Input: root = [1,2,2,3,3,null,null,4,4]
 * Output: false
 * <p>
 * Example 3:
 * <p>
 * Input: root = []
 * Output: true
 * <p>
 * Constraints:
 * - The number of nodes is in the range [0, 5000].
 * - -10000 <= Node.val <= 10000
 */
public class BalancedBinaryTree {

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

    public static boolean isBalanced(TreeNode root) {
        boolean[] result = new boolean[]{true};
        dfsPostOrder(root, result);
        return result[0];
    }

    private static int dfsPostOrder(TreeNode node, boolean[] result) {
        if (node == null || !result[0]) {
            return 0;
        }

        int left = dfsPostOrder(node.left, result);
        int right = dfsPostOrder(node.right, result);

        if (Math.abs(left - right) > 1) {
            result[0] = false;
        }

        return 1 + Math.max(left, right);
    }

    public static void main(String[] args) {

        // Test 1: Empty tree
        test(null, true);

        // Test 2: Single node
        test(new TreeNode(1), true);

        // Test 3: Root with left child
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        null),
                true
        );

        // Test 4: Root with right child
        test(
                new TreeNode(1,
                        null,
                        new TreeNode(2)),
                true
        );

        // Test 5: Root with two children
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        new TreeNode(3)),
                true
        );

        // Test 6: LeetCode balanced example
        test(
                new TreeNode(3,
                        new TreeNode(9),
                        new TreeNode(20,
                                new TreeNode(15),
                                new TreeNode(7))),
                true
        );

        // Test 7: LeetCode unbalanced example
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(3,
                                        new TreeNode(4),
                                        new TreeNode(4)),
                                new TreeNode(3)),
                        new TreeNode(2)),
                false
        );

        // Test 8: Left-skewed tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(3),
                                null),
                        null),
                false
        );

        // Test 9: Right-skewed tree
        test(
                new TreeNode(1,
                        null,
                        new TreeNode(2,
                                null,
                                new TreeNode(3))),
                false
        );

        // Test 10: Perfect binary tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(4),
                                new TreeNode(5)),
                        new TreeNode(3,
                                new TreeNode(6),
                                new TreeNode(7))),
                true
        );

        // Test 11: Balanced root, unbalanced subtree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(4,
                                        new TreeNode(5),
                                        null),
                                null),
                        new TreeNode(3,
                                new TreeNode(6),
                                new TreeNode(7))),
                false
        );

        // Test 12: Negative and duplicate values
        test(
                new TreeNode(-5,
                        new TreeNode(-5,
                                new TreeNode(-5),
                                null),
                        new TreeNode(-5)),
                true
        );

        // Test 13: Boundary values
        test(
                new TreeNode(0,
                        new TreeNode(-10000),
                        new TreeNode(10000)),
                true
        );

        // Test 14: Large unbalanced tree
        TreeNode skewedRoot = new TreeNode(0);
        TreeNode current = skewedRoot;

        for (int i = 1; i < 200; i++) {
            current.left = new TreeNode(i);
            current = current.left;
        }

        test(skewedRoot, false);

        // Test 15: Large complete binary tree
        int size = 5000;
        TreeNode[] nodes = new TreeNode[size];

        for (int i = 0; i < size; i++) {
            nodes[i] = new TreeNode(i);
        }

        for (int i = 0; i < size; i++) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;

            if (left < size) {
                nodes[i].left = nodes[left];
            }

            if (right < size) {
                nodes[i].right = nodes[right];
            }
        }

        test(nodes[0], true);

        System.out.println("All 15 tests passed!");
    }

    private static void test(TreeNode root, boolean expected) {
        boolean actual = isBalanced(root);

        if (actual != expected) {
            throw new AssertionError(
                    "Test failed!"
                            + "\nExpected: " + expected
                            + "\nActual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}

package days.day36;

/*
 * LeetCode 1448 - Count Good Nodes in Binary Tree
 * Difficulty: Medium
 *
 * Given a binary tree root, a node X in the tree is named
 * good if in the path from root to X there are no nodes
 * with a value greater than X.
 *
 * Return the number of good nodes in the binary tree.
 *
 * Example 1:
 *
 *          3
 *         / \
 *        1   4
 *       /   / \
 *      3   1   5
 *
 * Output: 4
 *
 * Example 2:
 *
 *          3
 *         /
 *        3
 *       / \
 *      4   2
 *
 * Output: 3
 *
 * Example 3:
 *
 * Input: root = [1]
 * Output: 1
 *
 * Constraints:
 * - The number of nodes is in the range [1, 100000].
 * - Each node's value is between -10000 and 10000.
 */

public class CountGoodNodesInBinaryTree {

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

    public static int goodNodes(TreeNode root) {
        return dfsPreOrder(root, Integer.MIN_VALUE);
    }

    private static int dfsPreOrder(TreeNode node, int maxValue) {
        if (node == null) {
            return 0;
        }

        boolean addCurrent = node.val >= maxValue;
        maxValue = Math.max(node.val, maxValue);

        int leftCount = dfsPreOrder(node.left, maxValue);
        int rightCount = dfsPreOrder(node.right, maxValue);

        return leftCount + rightCount + (addCurrent ? 1 : 0);
    }

    public static void main(String[] args) {

        // Test 1: Single node
        test(new TreeNode(1), 1);

        // Test 2: LeetCode example 1
        test(
                new TreeNode(3,
                        new TreeNode(1,
                                new TreeNode(3), null),
                        new TreeNode(4,
                                new TreeNode(1),
                                new TreeNode(5))),
                4
        );

        // Test 3: LeetCode example 2
        test(
                new TreeNode(3,
                        new TreeNode(3,
                                new TreeNode(4),
                                new TreeNode(2)),
                        null),
                3
        );

        // Test 4: All nodes are good
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        new TreeNode(3)),
                3
        );

        // Test 5: Only root is good
        test(
                new TreeNode(5,
                        new TreeNode(2),
                        new TreeNode(3)),
                1
        );

        // Test 6: Equal values
        test(
                new TreeNode(5,
                        new TreeNode(5),
                        new TreeNode(5)),
                3
        );

        // Test 7: Negative values
        test(
                new TreeNode(-3,
                        new TreeNode(-5),
                        new TreeNode(-1)),
                2
        );

        // Test 8: Increasing left-skewed tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(3,
                                        new TreeNode(4), null),
                                null),
                        null),
                4
        );

        // Test 9: Decreasing right-skewed tree
        test(
                new TreeNode(4,
                        null,
                        new TreeNode(3,
                                null,
                                new TreeNode(2,
                                        null,
                                        new TreeNode(1)))),
                1
        );

        // Test 10: Independent branches
        test(
                new TreeNode(2,
                        new TreeNode(10,
                                new TreeNode(5), null),
                        new TreeNode(3,
                                null, new TreeNode(4))),
                4
        );

        // Test 11: Good node below a bad node
        test(
                new TreeNode(5,
                        new TreeNode(1,
                                new TreeNode(6), null),
                        null),
                2
        );

        // Test 12: Mixed positive and negative values
        test(
                new TreeNode(0,
                        new TreeNode(-5,
                                new TreeNode(0),
                                new TreeNode(-1)),
                        new TreeNode(5,
                                new TreeNode(3),
                                new TreeNode(5))),
                4
        );

        // Test 13: Complete binary tree
        test(
                new TreeNode(4,
                        new TreeNode(2,
                                new TreeNode(1),
                                new TreeNode(3)),
                        new TreeNode(6,
                                new TreeNode(5),
                                new TreeNode(7))),
                3
        );

        // Test 14: Boundary values
        test(
                new TreeNode(-10000,
                        new TreeNode(-10000),
                        new TreeNode(10000)),
                3
        );

        // Test 15: Large complete binary tree
        int size = 100000;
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

        test(nodes[0], size);

        System.out.println("All 15 tests passed.");
    }

    private static void test(TreeNode root, int expected) {
        int actual = goodNodes(root);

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
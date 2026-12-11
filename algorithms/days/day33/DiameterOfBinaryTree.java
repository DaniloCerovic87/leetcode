
package days.day33;

/**
 * LeetCode 543 - Diameter of Binary Tree
 * Difficulty: Easy
 * <p>
 * Given the root of a binary tree, return the length
 * of the diameter of the tree.
 * <p>
 * The diameter of a binary tree is the length of the
 * longest path between any two nodes in the tree.
 * <p>
 * This path may or may not pass through the root.
 * <p>
 * The length of a path is represented by the number
 * of edges between its nodes.
 * <p>
 * Example 1:
 * <p>
 * 1
 * / \
 * 2   3
 * / \
 * 4   5
 * <p>
 * Input: root = [1,2,3,4,5]
 * Output: 3
 * <p>
 * Explanation:
 * The longest path can be 4 -> 2 -> 1 -> 3
 * or 5 -> 2 -> 1 -> 3.
 * <p>
 * Example 2:
 * <p>
 * 1
 * /
 * 2
 * <p>
 * Input: root = [1,2]
 * Output: 1
 * <p>
 * Example 3:
 * <p>
 * 1
 * /
 * 2
 * / \
 * 3   4
 * /     \
 * 5       6
 * <p>
 * Output: 4
 * <p>
 * Explanation:
 * The longest path is 5 -> 3 -> 2 -> 4 -> 6.
 * It does not pass through the root.
 * <p>
 * Constraints:
 * - The number of nodes is in the range [1, 10000].
 * - -100 <= Node.val <= 100
 */
public class DiameterOfBinaryTree {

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

    public static int diameterOfBinaryTree(TreeNode root) {
        int[] maxDiameter = new int[]{0};
        dfsPostOrder(root, maxDiameter);
        return maxDiameter[0];
    }

    private static int dfsPostOrder(TreeNode node, int[] max) {
        if (node == null) {
            return 0;
        }

        int left = dfsPostOrder(node.left, max);
        int right = dfsPostOrder(node.right, max);

        max[0] = Math.max(left + right, max[0]);
        return 1 + Math.max(left, right);
    }

    public static void main(String[] args) {

        // Test 1: Single node
        test(new TreeNode(1), 0);

        // Test 2: Root with left child
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        null),
                1
        );

        // Test 3: Root with right child
        test(
                new TreeNode(1,
                        null,
                        new TreeNode(2)),
                1
        );

        // Test 4: Root with two children
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        new TreeNode(3)),
                2
        );

        // Test 5: LeetCode example
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(4),
                                new TreeNode(5)),
                        new TreeNode(3)),
                3
        );

        // Test 6: Perfect binary tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(4),
                                new TreeNode(5)),
                        new TreeNode(3,
                                new TreeNode(6),
                                new TreeNode(7))),
                4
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
                3
        );

        // Test 8: Right-skewed tree
        test(
                new TreeNode(1,
                        null,
                        new TreeNode(2,
                                null,
                                new TreeNode(3,
                                        null,
                                        new TreeNode(4)))),
                3
        );

        // Test 9: Diameter does not pass through the root
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(3,
                                        new TreeNode(5),
                                        null),
                                new TreeNode(4,
                                        null,
                                        new TreeNode(6))),
                        null),
                4
        );

        // Test 10: Negative values
        test(
                new TreeNode(-1,
                        new TreeNode(-2,
                                new TreeNode(-4),
                                null),
                        new TreeNode(-3)),
                3
        );

        // Test 11: Duplicate values
        test(
                new TreeNode(5,
                        new TreeNode(5,
                                new TreeNode(5),
                                null),
                        new TreeNode(5)),
                3
        );

        // Test 12: Asymmetric tree
        test(
                new TreeNode(10,
                        new TreeNode(5,
                                new TreeNode(3,
                                        new TreeNode(1),
                                        null),
                                new TreeNode(7)),
                        new TreeNode(20,
                                null,
                                new TreeNode(30))),
                5
        );

        // Test 13: Zigzag tree
        test(
                new TreeNode(1,
                        new TreeNode(2,
                                null,
                                new TreeNode(3,
                                        new TreeNode(4,
                                                null,
                                                new TreeNode(5)),
                                        null)),
                        null),
                4
        );

        // Test 14: Boundary values
        test(
                new TreeNode(0,
                        new TreeNode(-100),
                        new TreeNode(100)),
                2
        );

        // Test 15: Large complete binary tree
        int size = 10000;
        TreeNode[] nodes = new TreeNode[size];

        for (int i = 0; i < size; i++) {
            nodes[i] = new TreeNode(i % 201 - 100);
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

        test(nodes[0], 25);

        System.out.println("All 15 tests passed!");
    }

    private static void test(TreeNode root, int expected) {
        int actual = diameterOfBinaryTree(root);

        if (expected != actual) {
            throw new AssertionError(
                    "Test failed!"
                            + "\nExpected: " + expected
                            + "\nActual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}

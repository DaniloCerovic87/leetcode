
package days.day32;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 145 - Binary Tree Postorder Traversal
 * Difficulty: Easy
 *
 * Given the root of a binary tree, return the postorder
 * traversal of its nodes' values.
 *
 * Traversal order:
 * Left -> Right -> Root
 *
 * Example 1:
 *
 *     1
 *      \
 *       2
 *      /
 *     3
 *
 * Input: root = [1,null,2,3]
 * Output: [3,2,1]
 *
 * Example 2:
 *
 *       1
 *      / \
 *     2   3
 *    / \
 *   4   5
 *
 * Input: root = [1,2,3,4,5]
 * Output: [4,5,2,3,1]
 *
 * Example 3:
 * Input: root = []
 * Output: []
 *
 * Example 4:
 * Input: root = [1]
 * Output: [1]
 *
 * Constraints:
 * - The number of nodes is in the range [0, 100].
 * - -100 <= Node.val <= 100
 *
 * Time complexity: O(n)
 * Auxiliary space complexity: O(h)
 * Output space complexity: O(n)
 *
 * n - number of nodes
 * h - height of the tree
 */
public class BinaryTreePostorderTraversal {

    public static List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        dfsPostOrder(root, result);
        return result;
    }

    private static void dfsPostOrder(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }

        dfsPostOrder(node.left, result);
        dfsPostOrder(node.right, result);
        result.add(node.val);
    }

    public static void main(String[] args) {

        // Test 1: Empty tree
        test(null, List.of());

        // Test 2: Single node
        test(new TreeNode(1), List.of(1));

        // Test 3: Left child
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        null),
                List.of(2, 1)
        );

        // Test 4: Right child
        test(
                new TreeNode(1,
                        null,
                        new TreeNode(2)),
                List.of(2, 1)
        );

        // Test 5: LeetCode example
        test(
                new TreeNode(1,
                        null,
                        new TreeNode(2,
                                new TreeNode(3),
                                null)),
                List.of(3, 2, 1)
        );

        // Test 6: Two children
        test(
                new TreeNode(1,
                        new TreeNode(2),
                        new TreeNode(3)),
                List.of(2, 3, 1)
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
                List.of(4, 5, 2, 6, 7, 3, 1)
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
                List.of(4, 3, 2, 1)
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
                List.of(4, 3, 2, 1)
        );

        // Test 10: Negative values
        test(
                new TreeNode(-1,
                        new TreeNode(-2,
                                new TreeNode(-4),
                                null),
                        new TreeNode(-3)),
                List.of(-4, -2, -3, -1)
        );

        // Test 11: Duplicate values
        test(
                new TreeNode(5,
                        new TreeNode(5,
                                new TreeNode(5),
                                null),
                        new TreeNode(5)),
                List.of(5, 5, 5, 5)
        );

        // Test 12: Mixed positive and negative values
        test(
                new TreeNode(0,
                        new TreeNode(-5,
                                new TreeNode(10),
                                new TreeNode(-10)),
                        new TreeNode(5)),
                List.of(10, -10, -5, 5, 0)
        );

        // Test 13: Asymmetric tree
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
                List.of(1, 3, 7, 5, 30, 20, 10)
        );

        // Test 14: Boundary values
        test(
                new TreeNode(0,
                        new TreeNode(-100),
                        new TreeNode(100)),
                List.of(-100, 100, 0)
        );

        // Test 15: Maximum number of nodes
        TreeNode root = new TreeNode(1);
        TreeNode current = root;

        for (int i = 2; i <= 100; i++) {
            current.right = new TreeNode(i);
            current = current.right;
        }

        List<Integer> expected = new ArrayList<>();

        for (int i = 100; i >= 1; i--) {
            expected.add(i);
        }

        test(root, expected);

        System.out.println("All tests passed!");
    }

    private static void test(TreeNode root, List<Integer> expected) {
        List<Integer> actual = postorderTraversal(root);

        if (!expected.equals(actual)) {
            throw new AssertionError(
                    "Test failed!"
                            + "\nExpected: " + expected
                            + "\nActual: " + actual
            );
        }

        System.out.println("Test passed.");
    }
}

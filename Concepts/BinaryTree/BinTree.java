//      1
//    /   \
//   2     6
//  / \   / \
// 3   4 7   8
//    /  / \ / \
//   5  9  10 11 12
//               /
//              13

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

class BNode {
    int data;
    BNode left;
    BNode right;

    BNode(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}

class Pair {
    BNode BNode;
    int hd;

    Pair(BNode BNode, int hd) {
        this.BNode = BNode;
        this.hd = hd;
    }
}

public class BinTree {
    static int idx = -1;

    static BNode buildPreorder(int[] preOrder) {
        idx++;

        if (preOrder[idx] == -1) {
            return null;
        }

        BNode BNode = new BNode(preOrder[idx]);

        BNode.left = buildPreorder(preOrder);
        BNode.right = buildPreorder(preOrder);

        return BNode;
    }

    static void inOrderTraversal(BNode root) {
        if (root == null) {
            return;
        }

        inOrderTraversal(root.left);

        System.out.print(root.data + " ");

        inOrderTraversal(root.right);
    }

    static void preOrderTraversal(BNode root) {
        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");

        preOrderTraversal(root.left);
        preOrderTraversal(root.right);
    }

    static void postOrderTraversal(BNode root) {
        if (root == null) {
            return;
        }

        postOrderTraversal(root.left);
        postOrderTraversal(root.right);

        System.out.print(root.data + " ");
    }

    static void levelOrderTraversal(BNode root) {
        if (root == null) {
            return;
        }

        Queue<BNode> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                BNode curr = q.remove();

                System.out.print(curr.data + " ");

                if (curr.left != null) {
                    q.add(curr.left);
                }

                if (curr.right != null) {
                    q.add(curr.right);
                }
            }

            System.out.println();
        }
    }

    static int ctBNodes(BNode root) {
        if (root == null) {
            return 0;
        }

        return ctBNodes(root.left) + ctBNodes(root.right) + 1;
    }

    static int height(BNode root) {
        if (root == null) {
            return 0;
        }

        return Math.max(height(root.left), height(root.right)) + 1;
    }

    static int sumOfBNodes(BNode root) {
        if (root == null) {
            return 0;
        }

        return sumOfBNodes(root.left) + sumOfBNodes(root.right) + root.data;
    }

    static int countLeafBNodes(BNode root) {
        if (root == null) {
            return 0;
        }

        if (root.left == null && root.right == null) {
            return 1;
        }

        int left = countLeafBNodes(root.left);
        int right = countLeafBNodes(root.right);

        return left + right;
    }

    static int countNonLeafBNodes(BNode root) {
        if (root == null) {
            return 0;
        }

        if (root.left == null && root.right == null) {
            return 0;
        }

        int left = countNonLeafBNodes(root.left);
        int right = countNonLeafBNodes(root.right);

        return 1 + left + right;
    }

    static int diameterBrute(BNode root) {
        if (root == null) {
            return 0;
        }

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        int leftDiameter = diameterBrute(root.left);
        int rightDiameter = diameterBrute(root.right);

        return Math.max(leftHeight + rightHeight + 1, Math.max(leftDiameter, rightDiameter));
    }

    static int diameterOptimized(BNode root, int[] height) {
        if (root == null) {
            height[0] = 0;
            return 0;
        }

        int[] leftHeight = new int[1];
        int[] rightHeight = new int[1];

        int leftDiameter = diameterOptimized(root.left, leftHeight);
        int rightDiameter = diameterOptimized(root.right, rightHeight);

        height[0] = 1 + Math.max(leftHeight[0], rightHeight[0]);

        int self = leftHeight[0] + rightHeight[0] + 1;

        return Math.max(self, Math.max(leftDiameter, rightDiameter));
    }

    static boolean isSameTree(BNode p, BNode q) {
        if (p == null && q == null) {
            return true;
        }

        if (p == null || q == null) {
            return false;
        }

        if (p.data != q.data) {
            return false;
        }

        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }

    static boolean isSubtree(BNode root, BNode subRoot) {

        if (subRoot == null) {
            return true;
        }

        if (root == null) {
            return false;
        }

        if (isSameTree(root, subRoot)) {
            return true;
        }

        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }

    static void topView(BNode root) {
        if (root == null) {
            return;
        }

        Queue<Pair> q = new LinkedList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        q.add(new Pair(root, 0));

        int min = 0;
        int max = 0;

        while (!q.isEmpty()) {
            Pair curr = q.remove();

            BNode BNode = curr.BNode;
            int hd = curr.hd;

            if (!map.containsKey(hd)) {
                map.put(hd, BNode.data);
            }

            min = Math.min(min, hd);
            max = Math.max(max, hd);

            if (BNode.left != null) {
                q.add(new Pair(BNode.left, hd - 1));
            }

            if (BNode.right != null) {
                q.add(new Pair(BNode.right, hd + 1));
            }
        }

        for (int i = min; i <= max; i++) {
            System.out.print(map.get(i) + " ");
        }
    }

    static void kthLevel(BNode root, int level, int k) {
        if (root == null) {
            return;
        }

        if (level == k) {
            System.out.print(root.data + " ");
            return;
        }

        kthLevel(root.left, level + 1, k);
        kthLevel(root.right, level + 1, k);
    }

    public static void main(String[] args) {
        int[] preOrder = { 1, 2, 3, -1, -1, 4, 5, -1, -1, -1, 6, 7, 9, -1, -1, 10, -1, -1, 8, 11, -1, -1, 12, 13, -1,
                -1, -1 };

        BNode root = buildPreorder(preOrder);

        // inOrderTraversal(root);
        // System.out.println();

        // preOrderTraversal(root);
        // System.out.println();

        // postOrderTraversal(root);
        // System.out.println();

        // levelOrderTraversal(root);
        // System.out.println();

        // System.out.println(ctBNodes(root));
        // System.out.println(height(root));
        // System.out.println(sumOfBNodes(root));
        // System.out.println(countLeafBNodes(root));
        // System.out.println(countNonLeafBNodes(root));
        // System.out.println(diameterBrute(root));
        // System.out.println(diameterOptimized(root, new int[1]));

        // BNode subRoot = new BNode(2);
        // subRoot.left = new BNode(3);
        // subRoot.right = new BNode(4);

        // System.out.println(isSubtree(root, subRoot));

        // topView(root);
        kthLevel(root, 1, 1);
    }
}
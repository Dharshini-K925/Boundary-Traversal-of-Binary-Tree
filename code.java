class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class Solution {

    public ArrayList<Integer> boundary(Node root) {
        ArrayList<Integer> result = new ArrayList<>();

        if (root == null) return result;
        if (!isLeaf(root)) result.add(root.data);

        addLeftBoundary(root.left, result);
        addLeafNodes(root, result);
        addRightBoundary(root.right, result);

        return result;
    }

    private boolean isLeaf(Node node) {
        return node != null && node.left == null && node.right == null;
    }

    private void addLeftBoundary(Node node, ArrayList<Integer> res) {
        while (node != null) {
            if (!isLeaf(node)) res.add(node.data);
            if (node.left != null) node = node.left;
            else node = node.right;
        }
    }

    private void addLeafNodes(Node node, ArrayList<Integer> res) {
        if (node == null) return;

        if (isLeaf(node)) {
            res.add(node.data);
            return;
        }

        addLeafNodes(node.left, res);
        addLeafNodes(node.right, res);
    }

    private void addRightBoundary(Node node, ArrayList<Integer> res) {
        Stack<Integer> st = new Stack<>();

        while (node != null) {
            if (!isLeaf(node)) st.push(node.data);

            if (node.right != null) node = node.right;
            else node = node.left;
        }

        while (!st.isEmpty()) res.add(st.pop());
    }
}

public class Main {
    public static void main(String[] args) {

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.left.right.left = new Node(7);
        root.left.right.right = new Node(8);
        root.right.right = new Node(6);

        Solution sol = new Solution();
        ArrayList<Integer> boundaryTraversal = sol.boundary(root);

        System.out.println("Boundary Traversal (Anti-clockwise): " + boundaryTraversal);
    }
}

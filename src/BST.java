public class BST {

    // Node class
    class Node {
        int data;
        Node left, right;

        Node(int value) {
            data = value;
            left = right = null;
        }
    }

    Node root;

    Node insert(Node node, int value) {
        if (node == null) return new Node(value);
        if (value < node.data) node.left = insert(node.left, value);
        else if (value > node.data) node.right = insert(node.right, value);
        return node;
    }

    void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.data + " ");
            inorder(node.right);
        }
    }

    void preorder(Node node) {
        if (node != null) {
            System.out.print(node.data + " ");
            preorder(node.left);
            preorder(node.right);
        }
    }

    void postorder(Node node) {
        if (node != null) {
            postorder(node.left);
            postorder(node.right);
            System.out.print(node.data + " ");
        }
    }

    boolean search(Node node, int key) {
        if (node == null) return false;
        if (node.data == key) return true;
        if (key < node.data) return search(node.left, key);
        return search(node.right, key);
    }

    int findMin(Node node) {
        while (node.left != null) node = node.left;
        return node.data;
    }

    int findMax(Node node) {
        while (node.right != null) node = node.right;
        return node.data;
    }

    Node delete(Node node, int key) {
        if (node == null) return null;

        if (key < node.data) node.left = delete(node.left, key);
        else if (key > node.data) node.right = delete(node.right, key);
        else {
            // Node with 0 or 1 child
            if (node.left == null) return node.right;
            else if (node.right == null) return node.left;

            // Node with 2 children
            node.data = findMin(node.right);
            node.right = delete(node.right, node.data);
        }
        return node;
    }

    int countNodes(Node node) {
        if (node == null) return 0;
        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    int countLeafNodes(Node node) {
        if (node == null) return 0;
        if (node.left == null && node.right == null) return 1;
        return countLeafNodes(node.left) + countLeafNodes(node.right);
    }

    int height(Node node) {
        if (node == null) return 0;
        return 1 + Math.max(height(node.left), height(node.right));
    }

    public static void main(String[] args) {
        BST tree = new BST();
        int[] elements = {50, 30, 70, 20, 40, 60, 80};

        // Insert all elements
        for (int val : elements) {
            tree.root = tree.insert(tree.root, val);
        }

        // Traversals
        System.out.print("Inorder Traversal: ");
        tree.inorder(tree.root);
        System.out.println();

        System.out.print("Preorder Traversal: ");
        tree.preorder(tree.root);
        System.out.println();

        System.out.print("Postorder Traversal: ");
        tree.postorder(tree.root);
        System.out.println();

        // Search
        System.out.println("Search 60: " + tree.search(tree.root, 60));

        // Delete node 80
        tree.root = tree.delete(tree.root, 80);
        System.out.print("Inorder after deleting 80: ");
        tree.inorder(tree.root);
        System.out.println();

        // Min & Max
        System.out.println("Minimum value: " + tree.findMin(tree.root));
        System.out.println("Maximum value: " + tree.findMax(tree.root));

        // Count nodes
        System.out.println("Total nodes: " + tree.countNodes(tree.root));
        System.out.println("Leaf nodes: " + tree.countLeafNodes(tree.root));

        // Tree height
        System.out.println("Tree height: " + tree.height(tree.root));
    }
}

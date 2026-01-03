public class RB_Tree {

    class Node {
        int value;
        boolean color; // true = RED, false = BLACK
        Node left;
        Node right;
        Node parent;

        Node(int value) {
            this.value = value;
            this.color = true; // new nodes are RED
        }
    }

    private Node root;

    public Node getRoot() {
        return root;
    }

    private boolean isRed(Node node) {
        if (node == null)
            return false;
        return node.color;
    }

    private void rotateLeft(Node head) {
        Node rightChild = head.right;
        head.right = rightChild.left;

        if (rightChild.left != null)
            rightChild.left.parent = head;

        rightChild.parent = head.parent;

        if (head.parent == null)
            root = rightChild;
        else if (head == head.parent.left)
            head.parent.left = rightChild;
        else
            head.parent.right = rightChild;

        rightChild.left = head;
        head.parent = rightChild;
    }

    private void rotateRight(Node head) {
        Node leftChild = head.left;
        head.left = leftChild.right;

        if (leftChild.right != null)
            leftChild.right.parent = head;

        leftChild.parent = head.parent;

        if (head.parent == null)
            root = leftChild;
        else if (head == head.parent.right)
            head.parent.right = leftChild;
        else
            head.parent.left = leftChild;

        leftChild.right = head;
        head.parent = leftChild;
    }

    public void addValue(int value) {
        Node node = new Node(value);
        root = insertNode(root, node);
        fixInsert(node);
    }

    private Node insertNode(Node head, Node node) {
        if (head == null)
            return node;

        if (node.value < head.value) {
            head.left = insertNode(head.left, node);
            head.left.parent = head;
        } else if (node.value > head.value) {
            head.right = insertNode(head.right, node);
            head.right.parent = head;
        }

        return head;
    }

    private void fixInsert(Node node) {
        while (node != root && isRed(node.parent)) {

            Node parent = node.parent;
            Node grandParent = parent.parent;

            if (parent == grandParent.left) {
                Node uncle = grandParent.right;

                if (isRed(uncle)) {
                    parent.color = false;
                    uncle.color = false;
                    grandParent.color = true;
                    node = grandParent;
                } else {
                    if (node == parent.right) {
                        node = parent;
                        rotateLeft(node);
                    }

                    parent.color = false;
                    grandParent.color = true;
                    rotateRight(grandParent);
                }

            } else {
                Node uncle = grandParent.left;

                if (isRed(uncle)) {
                    parent.color = false;
                    uncle.color = false;
                    grandParent.color = true;
                    node = grandParent;
                } else {
                    if (node == parent.left) {
                        node = parent;
                        rotateRight(node);
                    }

                    parent.color = false;
                    grandParent.color = true;
                    rotateLeft(grandParent);
                }
            }
        }

        root.color = false;
    }

    public void printTree(Node head, int space) {
        if (head == null)
            return;

        space += 6;

        printTree(head.right, space);

        System.out.println(
                " ".repeat(space) +
                        head.value +
                        (head.color ? " (R)" : " (B)")
        );

        printTree(head.left, space);
    }

    public void print() {
        printTree(root, 0);
    }
}
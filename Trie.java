import java.util.ArrayList;

public class Trie {

    private class Node {
        char value;
        boolean isEnd;
        ArrayList<Node> children = new ArrayList<>();

        Node(char value) {
            this.value = value;
        }
    }

    private Node root = new Node('\0'); // dummy root

    private Node findChild(Node node, char c) {
        for (Node child : node.children) {
            if (child.value == c)
                return child;
        }
        return null;
    }

    public void addText(String word) {
        Node current = root;

        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            Node child = findChild(current, c);

            if (child == null) {
                child = new Node(c);
                current.children.add(child);
            }

            current = child;
        }

        current.isEnd = true;
    }

    public void print(Node node, int depth) {
        if (node == null) return;

        if (node.value != '\0')
            System.out.println(" ".repeat(depth) + node.value + (node.isEnd ? "*" : ""));

        for (Node child : node.children)
            print(child, depth + 2);
    }

    public void print() {
        print(root, 0);
    }
}

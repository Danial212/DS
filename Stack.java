public class Stack<T> {
    private Node<T> start;
    private Node<T> currentNode;
    private int index = 0;

    public void insert(T a) {
        Node<T> next = new Node<T>(a);

        if (start == null) {
            currentNode = start = next;
        } else {
            currentNode.nextNode = next;
            next.previousNode = currentNode;
            currentNode = next;
        }
        index++;
    }

    public T pop() {
        if (index < 0)
            return null;
        Node<T> temp = currentNode;
        currentNode = currentNode.previousNode;
        if (currentNode != null)
            currentNode.nextNode = null;
        else
            start = null;
        return temp.value;
    }

    public void printList() {
        System.out.println("Printing the whole list:");
        Node<T> node = start;
        int counter = 1;
        while (node != null) {
            System.out.println(counter++ + " :" + node.value);
            node = node.nextNode;
        }
    }

}

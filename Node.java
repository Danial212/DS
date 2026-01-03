public class Node<T>{
    T value;
    Node<T> nextNode;
    Node<T> previousNode;

    Node(T value){
        this.value = value;
    }
    Node(){};
}

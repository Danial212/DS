public class Main {
    public static void main(String[] args) {
        System.out.println("Testing Data Structures");

        Trie trie = new Trie();

        trie.addText("Test1");
        trie.addText("Test2");
        trie.addText("Test3");
        trie.addText("Fuck");
        trie.addText("Test2Fuci");


        trie.print();

    }
}

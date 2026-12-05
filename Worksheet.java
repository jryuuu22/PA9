import java.util.ArrayList;
import java.util.List;

/** PA9 Part 1 worksheet. Hardcode each answer in its method below. */
public class Worksheet {
    /** Q1.1(a) Huffman leaves, left to right within each level from bottom to top. */
    public static ArrayList<HuffmanNode> q1aEncodeChar() {
        ArrayList<HuffmanNode> nodeList = new ArrayList<>();
        nodeList.add(new HuffmanNode('0', 1, "10010"));
        nodeList.add(new HuffmanNode('1', 1, "10011"));
        nodeList.add(new HuffmanNode('2', 1, "10100"));
        nodeList.add(new HuffmanNode('4', 1, "10101"));
        nodeList.add(new HuffmanNode('5', 1, "11000"));
        nodeList.add(new HuffmanNode('6', 1, "11001"));
        nodeList.add(new HuffmanNode('c', 1, "11010"));
        nodeList.add(new HuffmanNode('d', 1, "11011"));
        nodeList.add(new HuffmanNode('s', 1, "1000"));
        nodeList.add(new HuffmanNode('3', 2, "1011"));
        nodeList.add(new HuffmanNode('\n', 5, "111"));
        nodeList.add(new HuffmanNode('A', 6, "00"));
        nodeList.add(new HuffmanNode('P', 6, "01"));
        return nodeList;
    }

    /** Q1.1(b) Huffman leaves, left to right within each level from bottom to top. */
    public static ArrayList<HuffmanNode> q1bEncodeChar() {
        ArrayList<HuffmanNode> nodeList = new ArrayList<>();
        nodeList.add(new HuffmanNode('T', 1, "0110"));
        nodeList.add(new HuffmanNode('d', 1, "0111"));
        nodeList.add(new HuffmanNode('e', 1, "1000"));
        nodeList.add(new HuffmanNode('i', 1, "1001"));
        nodeList.add(new HuffmanNode('m', 1, "1010"));
        nodeList.add(new HuffmanNode('o', 1, "1011"));
        nodeList.add(new HuffmanNode('s', 1, "1100"));
        nodeList.add(new HuffmanNode('u', 1, "1101"));
        nodeList.add(new HuffmanNode('y', 1, "000"));
        nodeList.add(new HuffmanNode(' ', 2, "001"));
        nodeList.add(new HuffmanNode('!', 2, "010"));
        nodeList.add(new HuffmanNode('t', 2, "111"));
        return nodeList;
    }

    /** Q1.2 B-tree nodes and their children, left to right within each level from bottom to top. */
    public static ArrayList<BNode> q2EncodeTree() {
        ArrayList<BNode> nodeList = new ArrayList<>();
        nodeList.add(new BNode(List.of(12, 23, 26)));
        nodeList.add(new BNode(List.of(41, 44, 50)));
        nodeList.add(new BNode(List.of(65)));
        nodeList.add(new BNode(List.of(69)));
        nodeList.add(new BNode(List.of(93, 95, 98)));
        nodeList.add(new BNode(List.of(34, 51)));
        nodeList.add(new BNode(List.of(88)));
        nodeList.add(new BNode(List.of(67)));
        nodeList.get(5).addChildren(nodeList.get(0));
        nodeList.get(5).addChildren(nodeList.get(1));
        nodeList.get(5).addChildren(nodeList.get(2));
        nodeList.get(6).addChildren(nodeList.get(3));
        nodeList.get(6).addChildren(nodeList.get(4));
        nodeList.get(7).addChildren(nodeList.get(5));
        nodeList.get(7).addChildren(nodeList.get(6));
        return nodeList;
    }

    /** Q1.3 Graph 1 BFS visit order starting at A. */
    public static String[] q3aBfs() {
        return new String[]{"A", "B", "E", "G", "C", "F", "D", "J", "H", "I"};
    }

    /** Q1.3 Graph 1 DFS visit order starting at A. */
    public static String[] q3aDfs() {
        return new String[]{"A", "G", "J", "D", "I", "H", "E", "B", "F", "C"};
    }

    /** Q1.3 Graph 2 BFS visit order starting at I. */
    public static String[] q3bBfs() {
        return new String[]{"I", "D", "G", "C", "E", "H", "B", "F", "J"};
    }

    /** Q1.3 Graph 2 DFS visit order starting at G. */
    public static String[] q3bDfs() {
        return new String[]{"G", "I", "D", "E", "C", "B", "H", "J", "F"};
    }

    /** Prints each B-tree node and the data stored in its children. */
    public static void main(String[] args) {
        for (BNode node : q2EncodeTree()) {
            ArrayList<List<Integer>> childData = new ArrayList<>();
            for (BNode child : node.children) {
                childData.add(child.data);
            }
            System.out.println(node.data + " -> " + childData);
        }
    }
}

/** A leaf of a Huffman tree. */
class HuffmanNode {
    public final char c;
    public final int freq;
    public final String path;

    public HuffmanNode(char c, int freq, String path) {
        this.c = c;
        this.freq = freq;
        this.path = path;
    }
}

/** A B-tree node with its keys and children in left-to-right order. */
class BNode {
    public final ArrayList<Integer> data;
    public final ArrayList<BNode> children;

    public BNode(List<Integer> data) {
        this.data = new ArrayList<>(data);
        this.children = new ArrayList<>();
    }

    public void addChildren(BNode child) {
        children.add(child);
    }
}
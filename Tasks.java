/*
 * Name: Jay Wu
 * PID: A19135498
 */

import java.util.HashMap;
import java.util.HashSet;
import java.util.PriorityQueue;

/** PA9 Part 2 DSA review. Problems A through D. */
public class Tasks {
    /** A node in a singly linked list of pandas. */
    public static class Node {
        public String item;
        public Node next;

        public Node(String item) {
            this.item = item;
            this.next = null;
        }
    }

    /** Problem A: returns true if any customer ID appears more than once, in O(n). */
    public static boolean raffleChecker(int[] entries) {
        HashSet<Integer> seen = new HashSet<>();
        for (int id : entries) {
            if (!seen.add(id)) {
                return true;
            }
        }
        return false;
    }

    /** Problem B: returns the item at the middle node, using one pass with slow and fast pointers. */
    public static String middleNode(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.item;
    }

    /** Problem C: returns true if newMessage can be built from the letters of oldMessage. */
    public static boolean canConstruct(String newMessage, String oldMessage) {
        int[] counts = new int[26];
        for (int i = 0; i < oldMessage.length(); i++) {
            counts[oldMessage.charAt(i) - 'A']++;
        }
        for (int i = 0; i < newMessage.length(); i++) {
            int idx = newMessage.charAt(i) - 'A';
            counts[idx]--;
            if (counts[idx] < 0) {
                return false;
            }
        }
        return true;
    }

    /** Problem D: returns the names of the k most frequent customers, in any order. */
    public static String[] frequentCustomers(String[] buyers, int k) {
        HashMap<String, Integer> freq = new HashMap<>();
        for (String name : buyers) {
            freq.put(name, freq.getOrDefault(name, 0) + 1);
        }

        PriorityQueue<String> heap = new PriorityQueue<>((a, b) -> freq.get(a) - freq.get(b));
        for (String name : freq.keySet()) {
            heap.add(name);
            if (heap.size() > k) {
                heap.poll();
            }
        }

        String[] result = new String[k];
        for (int i = k - 1; i >= 0; i--) {
            result[i] = heap.poll();
        }
        return result;
    }
}

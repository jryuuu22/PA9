/*
 * Name: Jay Wu
 * PID: A19135498
 */

import java.util.ArrayList;

/** PA9 Part 2 Problem E. A stack of donations that also returns the max in O(1). */
public class DonationStack {
    private final ArrayList<Integer> stack;
    private final ArrayList<Integer> maxStack;

    /** Creates an empty DonationStack. */
    public DonationStack() {
        stack = new ArrayList<>();
        maxStack = new ArrayList<>();
    }

    /** Adds amount to the top of the stack. */
    public void push(int amount) {
        stack.add(amount);
        if (maxStack.isEmpty()) {
            maxStack.add(amount);
        } else {
            maxStack.add(Math.max(amount, maxStack.get(maxStack.size() - 1)));
        }
    }

    /** Returns the most recently added element. */
    public int peek() {
        return stack.get(stack.size() - 1);
    }

    /** Removes and returns the most recently added element. */
    public int pop() {
        maxStack.remove(maxStack.size() - 1);
        return stack.remove(stack.size() - 1);
    }

    /** Returns the largest element currently in the stack. */
    public int max() {
        return maxStack.get(maxStack.size() - 1);
    }
}

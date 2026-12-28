package task6;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    // Evaluates a postfix integer expression using MyStack<Integer>
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = br.readLine();
        if (firstLine == null) return;
        int k = Integer.parseInt(firstLine.trim());

        MyStack<Integer> stack = new MyStack<>();
        StringTokenizer st = new StringTokenizer("");

        for (int i = 0; i < k; i++) {
            while (!st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) return;
                st = new StringTokenizer(line);
            }
            String token = st.nextToken();
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                // Pop right operand first, then left operand
                int right = stack.pop();
                int left = stack.pop();
                int res = switch (token) {
                    case "+" -> left + right;
                    case "-" -> left - right;
                    case "*" -> left * right;
                    default -> left / right;
                };
                stack.push(res);
            } else {
                stack.push(Integer.parseInt(token));
            }
        }

        System.out.println(stack.pop());
    }
}

class MyStack<T> {
    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data, Node<T> next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node<T> top;
    private int size;

    // Pushes an item onto the top in O(1)
    public void push(T item) {
        top = new Node<>(item, top);
        size++;
    }

    // Removes and returns the top item in O(1)
    public T pop() {
        T val = top.data;
        top = top.next;
        size--;
        return val;
    }

    // Returns the top item
    public T peek() {
        return top.data;
    }

    // Checks if the stack is empty
    public boolean empty() {
        return size == 0;
    }

    // Returns the number of items
    public int size() {
        return size;
    }
}
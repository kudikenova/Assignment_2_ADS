package task5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    // Checks bracket balance using MyStack
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        if (s == null) return;
        s = s.trim();

        MyStack<Character> stack = new MyStack<>();
        boolean balanced = true;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.empty()) {
                    balanced = false;
                    break;
                }
                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                        (c == ']' && top != '[') ||
                        (c == '}' && top != '{')) {
                    balanced = false;
                    break;
                }
            }
        }

        if (!stack.empty()) {
            balanced = false;
        }
        System.out.println(balanced ? "YES" : "NO");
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
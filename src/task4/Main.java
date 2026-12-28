package task4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Objects;
import java.util.StringTokenizer;

public class Main {
    // Removes matching nodes from a singly linked list, reverses it, and prints
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = br.readLine();
        if (firstLine == null) return;
        int n = Integer.parseInt(firstLine.trim());

        MyLinkedList<Integer> list = new MyLinkedList<>();
        StringTokenizer st = new StringTokenizer("");
        for (int i = 0; i < n; i++) {
            while (!st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) return;
                st = new StringTokenizer(line);
            }
            list.addLast(Integer.parseInt(st.nextToken()));
        }

        String xLine = br.readLine();
        while (xLine != null && xLine.isBlank()) {
            xLine = br.readLine();
        }
        if (xLine == null) return;
        int x = Integer.parseInt(xLine.trim());

        list.removeAll(x);
        list.reverse();
        list.print();
    }
}

class MyLinkedList<T> {
    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    // Appends a node to the end of the list
    public void addLast(T item) {
        Node<T> node = new Node<>(item);
        if (head == null) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    // Removes all nodes equal to target by relinking references
    public void removeAll(T target) {
        Node<T> prev = null;
        Node<T> curr = head;
        tail = null;
        int newSize = 0;

        while (curr != null) {
            Node<T> next = curr.next;
            if (Objects.equals(curr.data, target)) {
                if (prev == null) {
                    head = next;
                } else {
                    prev.next = next;
                }
                curr.next = null;
            } else {
                prev = curr;
                tail = curr;
                newSize++;
            }
            curr = next;
        }
        size = newSize;
    }

    // Reverses the list in place by flipping next pointers
    public void reverse() {
        Node<T> prev = null;
        Node<T> curr = head;
        tail = head;

        while (curr != null) {
            Node<T> next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    // Prints elements separated by spaces, or EMPTY if empty
    public void print() {
        if (head == null) {
            System.out.println("EMPTY");
            return;
        }
        StringBuilder sb = new StringBuilder();
        Node<T> curr = head;
        while (curr != null) {
            if (sb.length() > 0) sb.append(' ');
            sb.append(curr.data);
            curr = curr.next;
        }
        System.out.println(sb);
    }
}
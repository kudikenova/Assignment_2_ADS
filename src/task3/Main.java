package task3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    // Executes doubly linked list commands
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = br.readLine();
        if (firstLine == null) return;
        int q = Integer.parseInt(firstLine.trim());

        MyLinkedList<Integer> list = new MyLinkedList<>();
        StringBuilder out = new StringBuilder();

        for (int i = 0; i < q; i++) {
            String line = br.readLine();
            if (line == null || line.isBlank()) {
                i--;
                continue;
            }
            StringTokenizer st = new StringTokenizer(line);
            String cmd = st.nextToken();

            switch (cmd) {
                case "ADD_FIRST":
                    list.addFirst(Integer.parseInt(st.nextToken()));
                    break;
                case "ADD_LAST":
                    list.addLast(Integer.parseInt(st.nextToken()));
                    break;
                case "REMOVE_FIRST":
                    out.append(list.removeFirst()).append('\n');
                    break;
                case "REMOVE_LAST":
                    out.append(list.removeLast()).append('\n');
                    break;
                case "GET":
                    out.append(list.get(Integer.parseInt(st.nextToken()))).append('\n');
                    break;
                case "SIZE":
                    out.append(list.size()).append('\n');
                    break;
            }
        }
        System.out.print(out);
    }
}

class MyLinkedList<T> {
    private static class Node<T> {
        T data;
        Node<T> next;
        Node<T> previous;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    // Inserts a node at the front in O(1)
    public void addFirst(T item) {
        Node<T> node = new Node<>(item);
        if (head == null) {
            head = tail = node;
        } else {
            node.next = head;
            head.previous = node;
            head = node;
        }
        size++;
    }

    // Appends a node at the back in O(1)
    public void addLast(T item) {
        Node<T> node = new Node<>(item);
        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            node.previous = tail;
            tail = node;
        }
        size++;
    }

    // Removes and returns the first element in O(1)
    public T removeFirst() {
        T val = head.data;
        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.previous = null;
        }
        size--;
        return val;
    }

    // Removes and returns the last element in O(1)
    public T removeLast() {
        T val = tail.data;
        if (head == tail) {
            head = tail = null;
        } else {
            tail = tail.previous;
            tail.next = null;
        }
        size--;
        return val;
    }

    // Returns the element at the given index
    public T get(int index) {
        Node<T> curr;
        if (index < size / 2) {
            curr = head;
            for (int i = 0; i < index; i++) curr = curr.next;
        } else {
            curr = tail;
            for (int i = size - 1; i > index; i--) curr = curr.previous;
        }
        return curr.data;
    }

    // Returns the number of nodes
    public int size() {
        return size;
    }
}
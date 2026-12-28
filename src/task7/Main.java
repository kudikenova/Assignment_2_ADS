package task7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    // Executes FIFO service queue commands
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = br.readLine();
        if (firstLine == null) return;
        int q = Integer.parseInt(firstLine.trim());

        MyQueue<String> queue = new MyQueue<>();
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
                case "ENQUEUE":
                    queue.enqueue(st.nextToken());
                    break;
                case "DEQUEUE":
                    out.append(queue.dequeue()).append('\n');
                    break;
                case "PEEK":
                    out.append(queue.peek()).append('\n');
                    break;
                case "SIZE":
                    out.append(queue.size()).append('\n');
                    break;
            }
        }
        System.out.print(out);
    }
}

class MyQueue<T> {
    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> front;
    private Node<T> back;
    private int size;

    // Adds an item to the back in O(1)
    public void enqueue(T item) {
        Node<T> node = new Node<>(item);
        if (back == null) {
            front = back = node;
        } else {
            back.next = node;
            back = node;
        }
        size++;
    }

    // Removes and returns the front item in O(1)
    public T dequeue() {
        T val = front.data;
        front = front.next;
        if (front == null) {
            back = null;
        }
        size--;
        return val;
    }

    // Returns the front item
    public T peek() {
        return front.data;
    }

    // Checks if the queue is empty
    public boolean empty() {
        return size == 0;
    }

    // Returns the number of items
    public int size() {
        return size;
    }
}
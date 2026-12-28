package task8;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    // Simulates round-robin job scheduling using MyQueue<Job>
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = br.readLine();
        if (firstLine == null) return;
        StringTokenizer st = new StringTokenizer(firstLine);
        int n = Integer.parseInt(st.nextToken());
        int quantum = Integer.parseInt(st.nextToken());

        MyQueue<Job> queue = new MyQueue<>();
        for (int i = 0; i < n; i++) {
            String line = br.readLine();
            while (line != null && line.isBlank()) {
                line = br.readLine();
            }
            if (line == null) return;
            StringTokenizer jst = new StringTokenizer(line);
            String id = jst.nextToken();
            int time = Integer.parseInt(jst.nextToken());
            queue.enqueue(new Job(id, time));
        }

        long elapsed = 0;
        StringBuilder out = new StringBuilder();

        while (!queue.empty()) {
            Job job = queue.dequeue();
            int worked = Math.min(quantum, job.remainingTime);
            elapsed += worked;
            job.remainingTime -= worked;

            if (job.remainingTime > 0) {
                queue.enqueue(job);
            } else {
                out.append(job.id).append(' ').append(elapsed).append('\n');
            }
        }
        System.out.print(out);
    }
}

class Job {
    String id;
    int remainingTime;

    // Creates a job descriptor
    Job(String id, int remainingTime) {
        this.id = id;
        this.remainingTime = remainingTime;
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
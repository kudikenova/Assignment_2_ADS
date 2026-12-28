package task10;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    // Prints all integers in ascending order using a 1-based MyMinHeap
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = br.readLine();
        if (firstLine == null) return;
        int n = Integer.parseInt(firstLine.trim());

        MyMinHeap heap = new MyMinHeap(n);
        StringTokenizer st = new StringTokenizer("");
        for (int i = 0; i < n; i++) {
            while (!st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) return;
                st = new StringTokenizer(line);
            }
            heap.insert(Integer.parseInt(st.nextToken()));
        }

        StringBuilder out = new StringBuilder();
        boolean first = true;
        while (!heap.empty()) {
            if (!first) out.append(' ');
            out.append(heap.extractMin());
            first = false;
        }
        System.out.println(out);
    }
}

class MyMinHeap {
    private int[] data;
    private int size;

    // Allocates a 1-based min-heap array
    public MyMinHeap(int initialCapacity) {
        this.data = new int[Math.max(2, initialCapacity + 1)];
        this.size = 0;
    }

    // Inserts a value and restores heap order
    public void insert(int value) {
        if (size + 1 >= data.length) {
            int[] next = new int[data.length * 2];
            for (int i = 1; i <= size; i++) {
                next[i] = data[i];
            }
            data = next;
        }
        data[++size] = value;
        traverseUp(size);
    }

    // Returns the root minimum
    public int getMin() {
        return data[1];
    }

    // Removes and returns the minimum
    public int extractMin() {
        int min = data[1];
        data[1] = data[size--];
        if (size > 0) {
            heapify(1);
        }
        return min;
    }

    // Checks if the heap is empty
    public boolean empty() {
        return size == 0;
    }

    // Returns the number of elements
    public int size() {
        return size;
    }

    // Sifts up to preserve the min-heap invariant
    private void traverseUp(int index) {
        while (index > 1 && data[index] < data[parentOf(index)]) {
            int parent = parentOf(index);
            swap(index, parent);
            index = parent;
        }
    }

    // Sifts down to preserve the min-heap invariant
    private void heapify(int index) {
        int smallest = index;
        int left = leftChildOf(index);
        int right = rightChildOf(index);

        if (left <= size && data[left] < data[smallest]) {
            smallest = left;
        }
        if (right <= size && data[right] < data[smallest]) {
            smallest = right;
        }
        if (smallest != index) {
            swap(index, smallest);
            heapify(smallest);
        }
    }

    private int parentOf(int index) { return index / 2; }
    private int leftChildOf(int index) { return 2 * index; }
    private int rightChildOf(int index) { return 2 * index + 1; }

    private void swap(int i, int j) {
        int tmp = data[i];
        data[i] = data[j];
        data[j] = tmp;
    }
}
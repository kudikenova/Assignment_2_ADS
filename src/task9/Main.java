package task9;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    // Extracts the K largest integers using a 1-based MyMaxHeap
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = br.readLine();
        if (firstLine == null) return;
        StringTokenizer st = new StringTokenizer(firstLine);
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        MyMaxHeap heap = new MyMaxHeap(n);
        StringTokenizer dataSt = new StringTokenizer("");
        for (int i = 0; i < n; i++) {
            while (!dataSt.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) return;
                dataSt = new StringTokenizer(line);
            }
            heap.insert(Integer.parseInt(dataSt.nextToken()));
        }

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < k; i++) {
            if (i > 0) out.append(' ');
            out.append(heap.extractMax());
        }
        System.out.println(out);
    }
}

class MyMaxHeap {
    private int[] array;
    private int size;

    // Allocates a 1-based max-heap array
    public MyMaxHeap(int initialCapacity) {
        this.array = new int[Math.max(2, initialCapacity + 1)];
        this.size = 0;
    }

    // Inserts a value and restores heap order
    public void insert(int value) {
        if (size + 1 >= array.length) {
            int[] next = new int[array.length * 2];
            for (int i = 1; i <= size; i++) {
                next[i] = array[i];
            }
            array = next;
        }
        array[++size] = value;
        traverseUp(size);
    }

    // Returns the root maximum
    public int getMax() {
        return array[1];
    }

    // Removes and returns the maximum
    public int extractMax() {
        int max = array[1];
        array[1] = array[size--];
        if (size > 0) {
            heapify(1);
        }
        return max;
    }

    // Checks if the heap is empty
    public boolean empty() {
        return size == 0;
    }

    // Returns the number of elements
    public int size() {
        return size;
    }

    // Sifts up to preserve the max-heap invariant
    private void traverseUp(int index) {
        while (index > 1 && array[index] > array[parentOf(index)]) {
            int parent = parentOf(index);
            swap(index, parent);
            index = parent;
        }
    }

    // Sifts down to preserve the max-heap invariant
    private void heapify(int index) {
        int largest = index;
        int left = leftChildOf(index);
        int right = rightChildOf(index);

        if (left <= size && array[left] > array[largest]) {
            largest = left;
        }
        if (right <= size && array[right] > array[largest]) {
            largest = right;
        }
        if (largest != index) {
            swap(index, largest);
            heapify(largest);
        }
    }

    private int parentOf(int index) { return index / 2; }
    private int leftChildOf(int index) { return 2 * index; }
    private int rightChildOf(int index) { return 2 * index + 1; }

    private void swap(int i, int j) {
        int tmp = array[i];
        array[i] = array[j];
        array[j] = tmp;
    }
}
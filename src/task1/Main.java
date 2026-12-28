package task1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    // Processes dynamic array commands and prints GET, REMOVE, and SIZE results
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = br.readLine();
        if (firstLine == null) return;
        int q = Integer.parseInt(firstLine.trim());

        MyArrayList<Integer> list = new MyArrayList<>();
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
                case "ADD":
                    list.add(Integer.parseInt(st.nextToken()));
                    break;
                case "INSERT":
                    int idx = Integer.parseInt(st.nextToken());
                    int val = Integer.parseInt(st.nextToken());
                    list.add(idx, val);
                    break;
                case "GET":
                    out.append(list.get(Integer.parseInt(st.nextToken()))).append('\n');
                    break;
                case "SET":
                    int sIdx = Integer.parseInt(st.nextToken());
                    int sVal = Integer.parseInt(st.nextToken());
                    list.set(sIdx, sVal);
                    break;
                case "REMOVE":
                    out.append(list.remove(Integer.parseInt(st.nextToken()))).append('\n');
                    break;
                case "SIZE":
                    out.append(list.size()).append('\n');
                    break;
            }
        }
        System.out.print(out);
    }
}

class MyArrayList<T> {
    private Object[] data;
    private int size;

    // Initializes the list with a default backing array
    public MyArrayList() {
        this.data = new Object[10];
        this.size = 0;
    }

    // Expands the backing array when full
    private void ensureCapacity() {
        if (size < data.length) return;
        int newCapacity = data.length + (data.length >> 1) + 1;
        Object[] next = new Object[newCapacity];
        for (int i = 0; i < size; i++) {
            next[i] = data[i];
        }
        data = next;
    }

    // Appends an element to the end
    public void add(T item) {
        ensureCapacity();
        data[size++] = item;
    }

    // Inserts an element at the given index
    public void add(int index, T item) {
        ensureCapacity();
        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }
        data[index] = item;
        size++;
    }

    // Returns the element at the given index
    @SuppressWarnings("unchecked")
    public T get(int index) {
        return (T) data[index];
    }

    // Replaces the element at the given index
    public void set(int index, T item) {
        data[index] = item;
    }

    // Removes and returns the element at the given index
    @SuppressWarnings("unchecked")
    public T remove(int index) {
        T removed = (T) data[index];
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        data[--size] = null;
        return removed;
    }

    // Returns the number of stored elements
    public int size() {
        return size;
    }
}
package task2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Objects;
import java.util.StringTokenizer;

public class Main {
    // Keeps only the first occurrence of each integer in order
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = br.readLine();
        if (firstLine == null) return;
        int n = Integer.parseInt(firstLine.trim());

        MyArrayList<Integer> unique = new MyArrayList<>();
        StringTokenizer st = new StringTokenizer("");
        for (int i = 0; i < n; i++) {
            while (!st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) return;
                st = new StringTokenizer(line);
            }
            int value = Integer.parseInt(st.nextToken());
            if (unique.indexOf(value) == -1) {
                unique.add(value);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < unique.size(); i++) {
            if (i > 0) sb.append(' ');
            sb.append(unique.get(i));
        }
        System.out.println(sb);
    }
}

class MyArrayList<T> {
    private Object[] data;
    private int size;

    // Initializes the list with a default capacity
    public MyArrayList() {
        this.data = new Object[16];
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

    // Returns the element at the given index
    @SuppressWarnings("unchecked")
    public T get(int index) {
        return (T) data[index];
    }

    // Returns the number of stored elements
    public int size() {
        return size;
    }

    // Returns the first index of item, or -1 if absent
    public int indexOf(T item) {
        for (int i = 0; i < size; i++) {
            if (Objects.equals(data[i], item)) {
                return i;
            }
        }
        return -1;
    }
}
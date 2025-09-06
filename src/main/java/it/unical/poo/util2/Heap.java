package poo.util2;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class Heap<T extends Comparable<? super T>> {
    private T[] heap;
    private int size; // size indica l'ultimo occupato
    int n; // numero di caselle nell'heap

    @SuppressWarnings("unchecked")
    public Heap(int n) {
        if (n <= 0)
            throw new IllegalArgumentException();
        this.n = n;
        size = 0;
        heap = (T[]) new Comparable[n + 1];
    }

    public int size() {
        return size;
    }

    public boolean contains(T x) {
        if (size == 0 || heap[1].compareTo(x) < 0)
            return false;
        for (int i = 1; i < size; i++) {
            if (heap[i].equals(x))
                return true;
        }
        return false;
    }

    public void clear() {
        for (int i = 1; i <= size; i++) {
            heap[i] = null;
        }
        size = 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 1; i <= size; i++) {
            sb.append(heap[i]);
            if (i < size)
                sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    public void add(T x) {
        if (size == n) {
            heap = java.util.Arrays.copyOf(heap, 2 * n + 1);
            n = 2 * n;
        }
        size++;
        heap[size] = x;
        // aggiustiamo l'heap a salire (upword)
        int i = size;
        while (i > 1) {
            if (heap[i].compareTo(heap[i / 2]) < 0) {
                T park = heap[i];
                heap[i] = heap[i / 2];
                heap[i / 2] = park;
                i = i / 2;
            } else {
                break;
            }
        }
    }

    public T remove() {
        if (size == 0)
            throw new NoSuchElementException();
        T r = heap[1];
        heap[1] = heap[size];
        heap[size] = null;
        size--;
        // aggiustiamo heap a scendere (downword)
        int i = 1;
        while (i < size / 2) {
            if (heap[i].compareTo(heap[i * 2]) > 0) {
                T park = heap[i];
                heap[i] = heap[i * 2];
                heap[i * 2] = park;
                i = i * 2;
            }
            if (heap[i].compareTo(heap[(i * 2) + 1]) > 0) {
                T park = heap[i];
                heap[i] = heap[(i * 2) + 1];
                heap[(i * 2) + 1] = park;
                i = (i * 2) + 1;
            } else {
                break;
            }
        }
        return r;
    }// remove minimo

    public T removee() {
        if (size == 0)
            throw new NoSuchElementException();
        T r = heap[1];
        heap[1] = heap[size];
        heap[size] = null;
        size--;
        // aggiustiamo heap a scendere (downword)
        int i = 1;
        while (i <= size / 2) {
            int j = 2 * i, k = j + 1;
            int z = j;
            if (k <= size && heap[k].compareTo(heap[z]) < 0)
                z = k;
            if (heap[i].compareTo(heap[z]) > 0) {
                T park = heap[i];
                heap[i] = heap[z];
                heap[z] = park;
                i = z;
            } else {
                break;
            }
        }
        return r;
    }// remove minimo di nigro

    public void remove(T x) {
        int i = 1;
        while (i <= size) {
            if (heap[i].equals(x))
                break;
            else
                i++;
        }
        if (i > size)
            return;
        heap[i] = null; // toglie x
        int limite = size;
        size = i - 1;
        for (int j = i + 1; j <= limite; j++) {
            T y = heap[j];
            heap[j] = null;
            add(y);
        }
    }

    public boolean equals(Object x) {
        return false;
    }

    public int HashCode() {
        return 0;
    }

    public Iterator<T> iterator() {
        return new Iteratore();
    }

    private class Iteratore implements Iterator<T> {

        @Override
        public boolean hasNext() {
            return false;
        }

        @Override
        public T next() {
            return null;
        }

        public void remove() {
        }

    }

    public static void main(String[] args) {
    }

}

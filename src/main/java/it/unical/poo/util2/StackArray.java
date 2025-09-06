package poo.util2;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class StackArray<T> extends StackAstratto<T> {
    private T[] pila;
    private int size = 0;

    @SuppressWarnings("unchecked")
    public StackArray(int n) {
        if (n < 1)
            throw new IllegalArgumentException();
        pila = (T[]) new Object[n];
    }

    public StackArray() {
        this(17);
    }

    public int size() {
        return size;
    }

    public T pop() {
        if (size == 0)
            throw new NoSuchElementException();
        T x = pila[size - 1];
        pila[size - 1] = null;
        size--;
        return x;
    }

    @Override
    @SuppressWarnings("unchecked")
    public void push(Object x) {
        if (size == pila.length)
            pila = java.util.Arrays.copyOf(pila, size * 2);
        pila[size] = (T) x;
        size++;
    }

    @Override
    public Iterator<T> iterator() {
        return new StackArrayIterator();
    }

    private class StackArrayIterator implements Iterator<T> {
        private int cor = -1;
        private boolean rimuovibile = false;

        public boolean hasNext() {
            if (cor == -1)
                return size > 0;
            return cor < size - 1;
        }

        public T next() {
            if (!hasNext())
                throw new NoSuchElementException();
            cor++;
            rimuovibile = true;
            return pila[cor];
        }

        public void remove() {
            if (!rimuovibile)
                throw new IllegalStateException();
            rimuovibile = false;
            for (int i = cor + 1; i < size; i++) {
                pila[i - 1] = pila[i];
            }
            pila[size - 1] = null;
            size--;
        }
    }
}

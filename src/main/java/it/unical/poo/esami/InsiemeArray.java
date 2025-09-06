package poo.esami;

import java.util.Iterator;

public class InsiemeArray<T> extends InsiemeAstratto<T> {

    private T[] array;
    private int size;

    @SuppressWarnings("unchecked")
    public InsiemeArray(int n) {
        size = 0;
        if (n <= 0) {
            throw new IllegalArgumentException();
        } else {
            array = (T[]) new Object[n];
        }
    }

    @SuppressWarnings("unchecked")
    @Override
    public void add(T x) {
        if (size >= array.length) {
            T[] copia = (T[]) new Object[array.length * 2];
            for (int i = 0; i < array.length; i++) {
                copia[i] = array[i];
            }
            array = copia;
        }
        if (this.contains(x))
            return;
        else {
            array[size] = x;
            size++;
        }
    }

    @Override
    public void addAll(Insieme<T> i) {
        for (T x : i) {
            if (!(this.contains(x))) {
                this.add(x);
            }
        }
    }

    @Override
    public Iterator<T> iterator() {
        return new Iteratore();
    }

    private class Iteratore implements Iterator<T> {

        int cor = 0;

        @Override
        public boolean hasNext() {
            if (array[cor] == null)
                return false;
            return true;
        }

        @Override
        public T next() {
            T x = array[cor];
            cor++;
            return x;
        }

        @Override
        public void remove() {
            if (cor > 0) {
                int pre = cor - 1;
                for (int i = pre; i < array.length - 1; i++) {
                    array[i] = array[i + 1];
                }
            }
        }
    }
}

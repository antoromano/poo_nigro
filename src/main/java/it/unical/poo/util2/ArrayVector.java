package poo.util2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArrayVector<T> extends AbstractVector<T> {

    private int size;
    private T[] array;

    @SuppressWarnings("unchecked")
    public ArrayVector(int cap) {
        if (cap <= 0)
            throw new IllegalArgumentException();
        array = (T[]) new Object[cap];
        size = 0;
    }

    public ArrayVector() // default
    {
        this(20);
    }

    @SuppressWarnings("unchecked")
    public ArrayVector(Vector<T> v) {
        array = (T[]) new Object[v.size()];
        for (int i = 0; i < v.size(); i++) {
            this.add(v.get(i));
        }
    }

    @Override
    public int size() {
        return size;
    }

    @SuppressWarnings("unchecked")
    private void espandi() {
        T arrayDoppio[] = (T[]) new Object[array.length * 2];
        System.arraycopy(array, 0, arrayDoppio, 0, size);
        array = arrayDoppio;
    }

    @SuppressWarnings("unchecked")
    private void contrai() {
        T arrayMezzo[] = (T[]) new Object[array.length / 2];
        System.arraycopy(array, 0, arrayMezzo, 0, size);
        array = arrayMezzo;
    }

    @Override
    public int indexOf(T elemento) {
        for (int i = 0; i < size; i++) {
            if (array[i].equals(elemento))
                return i;
        }
        return -1;
    }

    @Override
    public boolean contains(T elemento) {

        return indexOf(elemento) != -1;
    }

    @Override
    public T get(int indice) {
        if (indice < 0 || indice >= size) {
            throw new IndexOutOfBoundsException();
        }
        return array[indice];
    }

    @Override
    public T set(int indice, T o) {
        if (indice < 0 || indice >= size) {
            throw new IndexOutOfBoundsException();
        }
        T old = array[indice];
        array[indice] = o;
        return old;
    }

    @Override
    public void add(T o) {
        if (size == array.length) {
            espandi();
        }
        array[size] = o;
        size++;
    }

    @Override
    public void add(int indice, T o) {
        if (indice < 0 || indice >= size) {
            throw new IndexOutOfBoundsException();
        }
        if (size == array.length) {
            espandi();
        }
        for (int i = size; i > indice; i--) {
            array[i + 1] = array[i];
        }
        array[indice] = o;
        size++;
    }

    @Override
    public void remove(T o) {
        int ind = indexOf(o);
        if (ind == -1)
            return;
        remove(ind);

    }

    @Override
    public T remove(int indice) {
        if (indice < 0 || indice >= size) {
            throw new IndexOutOfBoundsException();
        }
        T old = array[indice];
        for (int i = indice + 1; i < size; i++) {
            array[i - 1] = array[i];
        }
        size--;
        array[size] = null;
        if (size < array.length / 2) {
            contrai();
        }
        return old;
    }

    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            array[i] = null;
        }
        size = 0;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public Vector<T> subVector(int da, int a) {
        if (da < 0 || da >= size || a < 0 || a > size || da >= a) {
            throw new RuntimeException();
        }
        Vector<T> v = new ArrayVector<T>(a - da);
        for (int j = da; j < a; j++) {
            v.add(array[j]);
        }
        return v;
    }

    @SuppressWarnings("unchecked")
    @Override
    public boolean equals(Object x) {
        if (!(x instanceof Vector))
            return false;
        if (x == this)
            return true;
        Vector<T> v = (Vector<T>) x;
        if (this.size() != this.size())
            return false;
        for (int i = 0; i < this.size; i++) {
            if (!array[i].equals(v.get(i)))
                return false;
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("[ ");
        for (int i = 0; i < size; i++) {
            sb.append(array[i]);
            if (i < size - 1)
                sb.append(", ");
        }
        sb.append(" ]");
        return sb.toString();
    }

    @Override
    public int hashCode() {
        final int MOLT = 41;
        int h = 0;
        for (int i = 0; i < size; i++) {
            h = h * MOLT + array[i].hashCode();
        }
        return h;
    }

    private class VIterator implements Iterator<T> {
        private int cor = -1; // indice o freccia dell'iteratore appena creato
        // se cor non è -1,allora deve puntare ad un elemento già consumato, già
        // restituito
        private boolean rimuovibile = false;

        public boolean hasNext() {
            if (cor == -1) {
                return size > 0;
            }
            return cor < size - 1;
        }

        public T next() {
            if (!hasNext())
                throw new NoSuchElementException();
            cor++;
            rimuovibile = true;
            return array[cor];
        }

        public void remove() {
            if (!rimuovibile)
                throw new IllegalStateException();
            rimuovibile = false;
            for (int i = cor + 1; i < size; i++) {
                array[i - 1] = array[i];
            }
            size--;
            array[size] = null;
            cor--;
        }
    }

    @Override
    public Iterator<T> iterator() {
        // TODO Auto-generated method stub
        return null;
    }

    public static void main(String[] args) {
        ArrayVector<Integer> lista = new ArrayVector<>();

    }
}

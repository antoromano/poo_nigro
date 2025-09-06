package poo.util;

public class ArrayVector implements Vector {

    private int size;
    private Object[] array;

    public ArrayVector(int cap) {
        if (cap <= 0)
            throw new IllegalArgumentException();
        array = new Object[cap];
        size = 0;
    }

    public ArrayVector() // default
    {
        array = new Object[20];
        size = 0;
    }

    @Override
    public int size() {
        return size;
    }

    private void espandi() {
        Object arrayDoppio[] = new Object[array.length * 2];
        System.arraycopy(array, 0, arrayDoppio, 0, size);
        array = arrayDoppio;
    }

    private void contrai() {
        Object arrayMezzo[] = new Object[array.length / 2];
        System.arraycopy(array, 0, arrayMezzo, 0, size);
        array = arrayMezzo;
    }

    @Override
    public int indexOf(Object o) {
        for (int i = 0; i < size; i++) {
            if (array[i].equals(o))
                return i;
        }
        return -1;
    }

    @Override
    public boolean contains(Object o) {
        for (int i = 0; i < size; i++) {
            if (array[i].equals(o))
                return true;
        }
        return false;
    }

    @Override
    public Object get(int indice) {
        if (indice < 0 || indice >= size) {
            throw new IndexOutOfBoundsException();
        }
        return array[indice];
    }

    @Override
    public Object set(int indice, Object o) {
        if (indice < 0 || indice >= size) {
            throw new IndexOutOfBoundsException();
        }
        Object old = array[indice];
        array[indice] = o;
        return old;
    }

    @Override
    public void add(Object o) {
        if (size == array.length) {
            espandi();
        }
        array[size] = o;
        size++;
    }

    @Override
    public void add(int indice, Object o) {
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
    public void remove(Object o) {
        int ind = indexOf(o);
        if (ind == -1)
            return;
        remove(ind);

    }

    @Override
    public Object remove(int indice) {
        if (indice < 0 || indice >= size) {
            throw new IndexOutOfBoundsException();
        }
        Object old = array[indice];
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
    public Vector subVector(int da, int a) {
        if (da < 0 || da >= size || a < 0 || a > size || da >= a) {
            throw new RuntimeException();
        }
        Vector v = new ArrayVector(a - da);
        for (int j = da; j < a; j++) {
            v.add(array[j]);
        }
        return v;
    }

    @Override
    public boolean equals(Object x) {
        if (!(x instanceof Vector))
            return false;
        if (x == this)
            return true;
        Vector v = (Vector) x;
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

}

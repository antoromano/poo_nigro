package poo.util2;

import java.util.Iterator;

public interface Vector<T> extends Iterable<T> { // esempio di ADT
    // è possibile utilizzare l'iteratore anche se qui è astratto
    default int size() // per default la size la implementa l'interfaccia
    {
        int c = 0;
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            it.next();// ignoro il valore ritornato
            c++;
        }
        return c;
    }

    public int indexOf(T elemento);

    default boolean contains(T o) {
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            it.next();
            if (it.equals(o))
                return true;
        }
        return false;
    }

    public default T get(int indice) {
        if (indice < 0 || indice >= size())
            throw new IndexOutOfBoundsException();
        int i = -1;
        for (T x : this) {
            i++;
            if (i == indice)
                return x;
        }
        return null;
    }

    public T set(int indice, T o);

    public void add(T o);

    public void add(int indice, T o);

    public void remove(T o);

    public T remove(int indice);

    default void clear() {
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    default boolean isEmpty() {
        return size() == 0;
    }

    public Vector<T> subVector(int da, int a);
}

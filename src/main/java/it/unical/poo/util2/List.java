package poo.util2;

import java.util.Comparator;
import java.util.ListIterator;

public interface List<T> extends Iterable<T> {

    default int size() {
        int s = 0;
        ListIterator<T> it = this.listIterator();
        while (it.hasNext()) {
            s++;
            it.next();
        }
        return s;
    }

    default void clear() {
        ListIterator<T> it = this.listIterator();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    default void addFirst(T e) {
        ListIterator<T> it = this.listIterator();
        it.add(e);
    }

    default void addLast(T e) {
        ListIterator<T> it = this.listIterator();
        while (it.hasNext()) {
            it.next();
        }
        it.add(e);
    }

    default T getFirst() {
        ListIterator<T> it = this.listIterator();
        T r;
        r = it.next();
        return r;
    }

    default T getLast() {
        ListIterator<T> it = this.listIterator();
        T r = null;
        while (it.hasNext()) {
            r = it.next();
        }
        return r;
    }

    default T removeFirst() {
        ListIterator<T> it = this.listIterator();
        T r;
        r = it.next();
        it.remove();
        return r;
    }

    default T removeLast() {
        ListIterator<T> it = this.listIterator(size());
        T r = it.next();
        it.remove();
        return r;
    }

    default boolean isEmpty() {
        return !(listIterator().hasNext());
    }

    default boolean isFull() {
        return false;
    }

    static <T> void Selectionsort(List<T> lista, Comparator<? super T> c) {

    }

    static <T> void Bubblesort(List<T> lista, Comparator<? super T> c) {
        if (lista.size() <= 1)
            return;
        boolean scambi = true;
        int limite = lista.size(), pus = 0;
        while (scambi) {
            ListIterator<T> lit = lista.listIterator();
            T x = lit.next(), y = null;
            int pos = 1;
            while (pos < limite) {
                y = lit.next();
                if (c.compare(x, y) > 0) {
                    lit.previous();
                    lit.set(x);
                    lit.previous();
                    lit.set(y);
                    x = lit.next();
                    scambi = true;
                    pus = pos;
                } else {
                    x = y;
                }
                pos++;
            }
            limite = pus;
        }
    }// ordina lista secondo il comparatore c , usando solo il listIterator e il
     // bubblesort

    ListIterator<T> listIterator();

    ListIterator<T> listIterator(int pos);

}// List

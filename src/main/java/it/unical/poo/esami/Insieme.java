package poo.esami;

import java.util.Iterator;

public interface Insieme<T> extends Iterable<T> { // non ordinato di default

    default int size() {
        Iterator<T> it = this.iterator();
        int size = 0;
        while (it.hasNext()) {
            size++;
            it.next();
        }
        return size;
    }

    default void clear() {
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    default boolean contains(T x) {
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            T y = it.next();
            if (x.equals(y))
                return true;
        }
        return false;
    }

    void add(T x);

    default void remove(T x) {
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            T y = it.next();
            if (x.equals(y)) {
                it.remove();
                return;
            }
        }
    }

    void addAll(Insieme<T> i);

    default void removeAll(Insieme<T> i) {
        Iterator<T> it2 = i.iterator();
        while (it2.hasNext()) {
            Iterator<T> it = this.iterator();
            T y = it2.next();
            while (it.hasNext()) {
                T x = it.next();
                if (x.equals(y)) {
                    it.remove();
                }
            }
        }

    }

    default void retainAll(Insieme<T> i) {
        Iterator<T> it2 = i.iterator();
        while (it2.hasNext()) {
            Iterator<T> it = this.iterator();
            T y = it2.next();
            while (it.hasNext()) {
                T x = it.next();
                if (!(x.equals(y))) {
                    it.remove();
                }
            }
        }
    }

}

package poo.util2;

import java.util.Iterator;

public interface CollezioneOrdinata<T extends Comparable<? super T>> extends Iterable<T> {

    default int size() {
        int s = 0;
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            s++;
        }
        return s;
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
        T y;
        while (it.hasNext()) {
            y = it.next();
            if (y == x) {
                return true;
            }
        }
        return false;
    }

    default void remove(T x) {
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            T e = it.next();
            if (e.equals(x)) {
                it.remove();
                break;
            }
        }
    }

    default T get(T e) {
        Iterator<T> it = this.iterator();
        T x;
        while (it.hasNext()) {
            x = it.next();
            if (x.equals(e))
                return x;
            if (x.compareTo(e) > 0)
                return null;
        }
        return null;
    }

    default boolean isEmpty() {
        Iterator<T> it = this.iterator();
        return !it.hasNext();
    }

    default boolean isFull() {
        return false;
    }

}

package poo.esami;

import java.util.Comparator;
import java.util.Iterator;

public interface SortedSet<T> extends Iterable<T> {
    Comparator<T> getComparator();

    void setComparatorAndSort(Comparator<T> c);

    default int size() {
        Iterator<T> it = this.iterator();
        int size = 0;
        while (it.hasNext()) {
            size++;
            it.next();
        }
        return size;
    }

    boolean add(T e);

    boolean addAll(SortedSet<T> i);

    default boolean remove(T e) {
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            T x = it.next();
            if (x.equals(e)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    default boolean removeAll(SortedSet<T> i) {
        Iterator<T> it2 = i.iterator();
        boolean cond = false;
        while (it2.hasNext()) {
            T x = it2.next();
            Iterator<T> it = this.iterator();
            while (it.hasNext()) {
                T y = it.next();
                if (x.equals(y)) {
                    it.remove();
                    cond = true;
                    break;
                }
            }
        }
        return cond;
    }

    default void clear() {
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    default boolean contains(T e) {
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            T x = it.next();
            if (x.equals(e))
                return true;
        }
        return false;
    }

    default boolean retainAll(SortedSet<T> i) {
        Iterator<T> it2 = i.iterator();
        boolean cond = false;
        while (it2.hasNext()) {
            T x = it2.next();
            Iterator<T> it = this.iterator();
            while (it.hasNext()) {
                T y = it.next();
                if (!(x.equals(y))) {
                    it.remove();
                    cond = true;
                    break;
                }
            }
        }
        return cond;
    }
}

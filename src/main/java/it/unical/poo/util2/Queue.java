package poo.util2;

import java.util.Iterator;

public interface Queue<T> extends Iterable<T> {

    default int size() {
        Iterator<T> it = this.iterator();
        int s = 0;
        while (it.hasNext()) {
            it.next();
            s++;
        }
        return s;
    }// size

    default void clear() {
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    void offer(T x);// aggiungi in coda

    default T remove()// togli l'elemento più vecchio
    {
        Iterator<T> it = this.iterator();
        T x = null;
        while (it.hasNext()) {
            x = it.next();
            if (!it.hasNext()) {
                it.remove();
                break;
            }
        }
        return x;
    }

    default T peek()// elemento più vecchio senza rimuoverlo
    {
        Iterator<T> it = this.iterator();
        T x = null;
        while (it.hasNext()) {
            x = it.next();
            if (!it.hasNext()) {
                break;
            }
        }
        return x;
    }

    default boolean isEmpty() {
        Iterator<T> it = this.iterator();
        return !it.hasNext();
    }

    boolean isFull();

}
